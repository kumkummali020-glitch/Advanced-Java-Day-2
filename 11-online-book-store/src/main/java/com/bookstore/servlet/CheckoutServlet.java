package com.bookstore.servlet;

import com.bookstore.model.Book;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import java.util.Map;

@WebServlet("/checkout")
public class CheckoutServlet extends HttpServlet {
    @SuppressWarnings("unchecked")
    private Book findBook(int id) {
        List<Book> books = (List<Book>) getServletContext().getAttribute("catalogue");
        if (books != null) {
            for (Book b : books) {
                if (b.getId() == id) return b;
            }
        }
        return null;
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();
        HttpSession session = req.getSession(false);
        Map<Integer, Integer> cart = (Map<Integer, Integer>) session.getAttribute("cart");

        out.println("<html><head><title>Order Summary</title></head><body>");
        req.getRequestDispatcher("/header").include(req, resp);
        out.println("<h2>Order Summary</h2>");

        if (cart == null || cart.isEmpty()) {
            out.println("<p>No items to checkout.</p>");
        } else {
            double total = 0;
            out.println("<ul>");
            for (Map.Entry<Integer, Integer> entry : cart.entrySet()) {
                Book b = findBook(entry.getKey());
                if (b != null) {
                    double sub = b.getPrice() * entry.getValue();
                    total += sub;
                    out.println("<li>" + b.getTitle() + " x " + entry.getValue() + " = Rs. " + sub + "</li>");
                }
            }
            out.println("</ul>");
            out.println("<p><strong>Total Paid: Rs. " + total + "</strong></p>");
            cart.clear();
            out.println("<p>Thank you for your order! Your cart has been emptied.</p>");
        }
        out.println("<p><a href='" + resp.encodeURL("catalog") + "'>Continue Shopping</a></p>");
        out.println("</body></html>");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        resp.sendRedirect(resp.encodeRedirectURL("cart"));
    }
}