package com.tcet.day2;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

public class XmlConfiguredServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();
        String greeting = getServletConfig().getInitParameter("greeting");
        String appName = getServletContext().getInitParameter("appName");
        out.println("<h2>" + greeting + "</h2>");
        out.println("<p>Application Name: " + appName + "</p>");
    }
}