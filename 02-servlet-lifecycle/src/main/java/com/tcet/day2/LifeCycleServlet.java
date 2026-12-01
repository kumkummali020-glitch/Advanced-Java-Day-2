package com.tcet.day2;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.concurrent.atomic.AtomicInteger;

@WebServlet(urlPatterns = "/life", loadOnStartup = 1)
public class LifeCycleServlet extends HttpServlet {
    private AtomicInteger hits;

    @Override
    public void init() throws ServletException {
        hits = new AtomicInteger(0);
        System.out.println("LifeCycleServlet: init() called - only once");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();
        int count = hits.incrementAndGet();
        out.println("<h2>Servlet Life Cycle</h2>");
        out.println("<p>Page hits so far: " + count + "</p>");
        out.println("<p><a href='life'>Refresh</a></p>");
    }

    @Override
    public void destroy() {
        System.out.println("LifeCycleServlet: destroy() called - total hits: " + hits);
    }
}