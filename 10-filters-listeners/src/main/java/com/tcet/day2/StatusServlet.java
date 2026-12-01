package com.tcet.day2;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/status")
public class StatusServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();
        out.println("<h2>Listener Status</h2>");
        out.println("<p>App Started: " + getServletContext().getAttribute("appStarted") + "</p>");
        out.println("<p>Active Users: " + getServletContext().getAttribute("activeUsers") + "</p>");
        out.println("<p><a href='index.html'>Home</a></p>");
    }
}