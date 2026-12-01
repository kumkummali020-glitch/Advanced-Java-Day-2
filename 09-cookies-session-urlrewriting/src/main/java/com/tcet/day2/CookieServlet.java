package com.tcet.day2;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/cookie")
public class CookieServlet extends HttpServlet {
    private String esc(String s) {
        if (s == null) return "";
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();
        String user = req.getParameter("user");
        String del = req.getParameter("delete");

        if ("1".equals(del)) {
            Cookie c = new Cookie("username", "");
            c.setMaxAge(0);
            c.setPath("/");
            resp.addCookie(c);
            out.println("<p>Cookie deleted.</p>");
        } else if (user != null && !user.trim().isEmpty()) {
            Cookie c = new Cookie("username", user.trim());
            c.setMaxAge(7 * 24 * 60 * 60);
            c.setPath("/");
            c.setHttpOnly(true);
            resp.addCookie(c);
            out.println("<p>Cookie set for user: " + esc(user) + "</p>");
        } else {
            String found = null;
            Cookie[] cookies = req.getCookies();
            if (cookies != null) {
                for (Cookie k : cookies) {
                    if ("username".equals(k.getName())) found = k.getValue();
                }
            }
            out.println("<p>Cookie username: " + (found == null ? "Not set" : esc(found)) + "</p>");
        }
        out.println("<p><a href='index.html'>Home</a></p>");
    }
}