package com.bookstore.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.io.PrintWriter;

public class HeaderServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        PrintWriter out = resp.getWriter();
        String storeName = getServletContext().getInitParameter("storeName");
        HttpSession session = req.getSession(false);
        String user = (session != null) ? (String) session.getAttribute("user") : "Guest";

        out.println("<div style='border-bottom:1px solid #ccc; padding-bottom:8px; margin-bottom:12px;'>");
        out.println("<strong>" + storeName + "</strong> | User: " + user + " | ");
        out.println("<a href='" + resp.encodeURL("catalog") + "'>Catalogue</a> | ");
        out.println("<a href='" + resp.encodeURL("cart") + "'>Cart</a> | ");
        out.println("<a href='" + resp.encodeURL("logout") + "'>Logout</a>");
        out.println("</div>");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        doGet(req, resp);
    }
}