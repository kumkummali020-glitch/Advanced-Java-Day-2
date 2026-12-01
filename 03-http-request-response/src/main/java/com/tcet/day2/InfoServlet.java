package com.tcet.day2;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/info")
public class InfoServlet extends HttpServlet {
    private String esc(String s) {
        if (s == null) return "";
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\"", "&quot;");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        resp.setContentType("text/html;charset=UTF-8");
        resp.setHeader("X-Demo-Header", "TCET-AdvJava");
        PrintWriter out = resp.getWriter();
        out.println("<h2>Request Information</h2>");
        out.println("<p>Method: " + esc(req.getMethod()) + "</p>");
        out.println("<p>URI: " + esc(req.getRequestURI()) + "</p>");
        out.println("<p>Context Path: " + esc(req.getContextPath()) + "</p>");
        out.println("<p>Browser: " + esc(req.getHeader("User-Agent")) + "</p>");
        out.println("<p>Client IP: " + esc(req.getRemoteAddr()) + "</p>");
        out.println("<p>name param: " + esc(req.getParameter("name")) + "</p>");
    }
}