package com.tcet.day2;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebInitParam;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(urlPatterns = "/greet", initParams = @WebInitParam(name = "greeting", value = "Welcome"))
public class GreetServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();
        String greeting = getServletConfig().getInitParameter("greeting");
        ServletContext ctx = getServletContext();
        String appName = ctx.getInitParameter("appName");
        ctx.log("GreetServlet was called");
        out.println("<h2>" + greeting + "!</h2>");
        out.println("<p>Application: " + appName + "</p>");
        out.println("<p>Server Info: " + ctx.getServerInfo() + "</p>");
        out.println("<p>Context Path: " + ctx.getContextPath() + "</p>");
    }
}