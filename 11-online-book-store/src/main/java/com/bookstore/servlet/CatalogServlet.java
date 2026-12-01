package com.bookstore.servlet;

import com.bookstore.model.Book;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebInitParam;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@WebServlet(urlPatterns = "/catalog", initParams = @WebInitParam(name = "currency", value = "Rs."), loadOnStartup = 1)
public class CatalogServlet extends HttpServlet {
    @Override
    @SuppressWarnings("unchecked")
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();

        out.println("<html><head><title>Book Catalogue</title></head><body>");
        req.getRequestDispatcher("/header").include(req, resp);

        AtomicInteger visits = (AtomicInteger) getServletContext().getAttribute("visitCount");
        int v = (visits != null) ? visits.incrementAndGet() : 1;
        Object activeUsers = getServletContext().getAttribute("activeUsers");
        String currency = getServletConfig().getInitParameter("currency");

        out.println("<h2>Book Catalogue</h2>");
        out.println("<p>Active Users: " + activeUsers + " | Total Catalogue Visits: " + v + "</p>");

        List<Book> books = (List<Book>) getServletContext().getAttribute("catalogue");
        out.println("<table border='1' cellpadding='6'><tr><th>ID</th><th>Title</th><th>Author</th><th>Price</th><th>Action</th></tr>");
        if (books != null) {
            for (Book b : books) {
                out.println("<tr><td>" + b.getId() + "</td><td>" + b.getTitle() + "</td><td>" + b.getAuthor() + "</td><td>" + currency + " " + b.getPrice() + "</td>");
                out.println("<td><form action='" + resp.encodeURL("cart") + "' method='post' style='margin:0;'>"
                        + "<input type='hidden' name='action' value='add'>"
                        + "<input type='hidden' name='id' value='" + b.getId() + "'>"
                        + "<input type='submit' value='Add to Cart'></form></td></tr>");
            }
        }
        out.println("</table></body></html>");
    }
}