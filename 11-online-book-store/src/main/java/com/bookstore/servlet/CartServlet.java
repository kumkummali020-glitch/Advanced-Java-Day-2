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

@WebServlet("/cart")
public class CartServlet extends HttpServlet {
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
        HttpSession session = req.getSession(false);
        Map<Integer, Integer> cart = (Map<Integer, Integer>) session.getAttribute("cart");
        String action = req.getParameter("action");
        String idStr = req.getParameter("id");

        try {
            int id = Integer.parseInt(idStr);
            if (findBook(id) == null) {
                resp.sendError(HttpServletResponse.SC_NOT_FOUND, "Unknown book id");
                return;
            }
            if ("add".equals(action)) {
                cart.merge(id, 1, Integer::sum);
            } else if ("remove".equals(action)) {
                cart.remove(id);
            }
        } catch (NumberFormatException e) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid book id");
            return;
        }
        resp.sendRedirect(resp.encodeRedirectURL("cart"));
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();
        HttpSession session = req.getSession(false);
        Map<Integer, Integer> cart = (Map<Integer, Integer>) session.getAttribute("cart");

        out.println("<html><head><title>Shopping Cart</title></head><body>");
        req.getRequestDispatcher("/header").include(req, resp);
        out.println("<h2>Your Shopping Cart</h2>");

        if (cart == null || cart.isEmpty()) {
            out.println("<p>Your cart is empty. <a href='" + resp.encodeURL("catalog") + "'>Browse Catalogue</a></p>");
        } else {
            double total = 0;
            out.println("<table border='1' cellpadding='6'><tr><th>Title</th><th>Qty</th><th>Price</th><th>Subtotal</th><th>Action</th></tr>");
            for (Map.Entry<Integer, Integer> entry : cart.entrySet()) {
                Book b = findBook(entry.getKey());
                if (b != null) {
                    int qty = entry.getValue();
                    double sub = b.getPrice() * qty;
                    total += sub;
                    out.println("<tr><td>" + b.getTitle() + "</td><td>" + qty + "</td><td>Rs. " + b.getPrice() + "</td><td>Rs. " + sub + "</td>");
                    out.println("<td><form action='" + resp.encodeURL("cart") + "' method='post' style='margin:0;'>"
                            + "<input type='hidden' name='action' value='remove'>"
                            + "<input type='hidden' name='id' value='" + b.getId() + "'>"
                            + "<input type='submit' value='Remove'></form></td></tr>");
                }
            }
            out.println("</table>");
            out.println("<p><strong>Total: Rs. " + total + "</strong></p>");
            out.println("<form action='" + resp.encodeURL("checkout") + "' method='post'><input type='submit' value='Checkout'></form>");
        }
        out.println("</body></html>");
    }
}