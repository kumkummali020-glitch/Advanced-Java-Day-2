package com.feedback.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();
        out.println("<html><head><title>Feedback Login</title></head><body>");
        out.println("<h2>Student Feedback Portal - Login</h2>");
        if (req.getAttribute("error") != null) {
            out.println("<p style='color:red;'>" + req.getAttribute("error") + "</p>");
        }
        out.println("<form action='login' method='post'>");
        out.println("Username: <input type='text' name='username' required><br><br>");
        out.println("Password: <input type='password' name='password' required><br><br>");
        out.println("<input type='submit' value='Login'>");
        out.println("</form>");
        out.println("<p><small>Demo: student / java123</small></p>");
        out.println("</body></html>");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String user = req.getParameter("username");
        String pass = req.getParameter("password");
        if ("student".equals(user) && "java123".equals(pass)) {
            HttpSession session = req.getSession();
            req.changeSessionId();
            session.setAttribute("user", user);
            resp.sendRedirect("feedback");
        } else {
            req.setAttribute("error", "Invalid credentials.");
            doGet(req, resp);
        }
    }
}