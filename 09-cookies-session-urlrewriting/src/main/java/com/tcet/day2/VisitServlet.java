package com.tcet.day2;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/visit")
public class VisitServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        HttpSession session = req.getSession();
        Integer count = (Integer) session.getAttribute("count");
        count = (count == null) ? 1 : count + 1;
        session.setAttribute("count", count);

        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();
        String url = resp.encodeURL("visit");
        out.println("<h2>Session Visit Counter</h2>");
        out.println("<p>You have visited " + count + " times in this session.</p>");
        out.println("<p>Session ID: " + session.getId() + "</p>");
        out.println("<p><a href='" + url + "'>Visit Again (URL Rewritten)</a></p>");
        out.println("<p><a href='index.html'>Home</a></p>");
    }
}