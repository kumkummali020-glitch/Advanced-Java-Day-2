package com.tcet.day2;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    private String esc(String s) {
        if (s == null) return "";
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\"", "&quot;");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        resp.sendRedirect("index.html");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String name = req.getParameter("name");
        String gender = req.getParameter("gender");
        String city = req.getParameter("city");
        String[] skills = req.getParameterValues("skill");

        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();
        if (name == null || name.trim().isEmpty()) {
            out.println("<p>Error: Name is required.</p><a href='index.html'>Back</a>");
            return;
        }
        out.println("<h2>Registration Details</h2>");
        out.println("<p>Name: " + esc(name) + "</p>");
        out.println("<p>Gender: " + esc(gender) + "</p>");
        out.println("<p>City: " + esc(city) + "</p>");
        out.println("<p>Skills: " + (skills == null ? "none" : esc(String.join(", ", skills))) + "</p>");
        out.println("<p><a href='index.html'>Register Another</a></p>");
    }
}