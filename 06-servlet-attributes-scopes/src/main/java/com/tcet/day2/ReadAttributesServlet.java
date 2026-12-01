package com.tcet.day2;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/read-attributes")
public class ReadAttributesServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();
        String msg = (String) req.getAttribute("msg");
        HttpSession session = req.getSession(false);
        String user = (session != null) ? (String) session.getAttribute("user") : null;
        Integer visitors = (Integer) getServletContext().getAttribute("visitors");
        out.println("<h2>Servlet Attributes &amp; Scopes</h2>");
        out.println("<p>Request scope (msg): " + msg + "</p>");
        out.println("<p>Session scope (user): " + user + "</p>");
        out.println("<p>Application scope (visitors): " + visitors + "</p>");
        out.println("<p><a href='index.html'>Home</a></p>");
    }
}