package com.tcet.day2;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/set-attributes")
public class SetAttributesServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setAttribute("msg", "Hello from Request Scope");
        req.getSession().setAttribute("user", "Asha");
        ServletContext ctx = getServletContext();
        synchronized (ctx) {
            Integer visitors = (Integer) ctx.getAttribute("visitors");
            ctx.setAttribute("visitors", visitors == null ? 1 : visitors + 1);
        }
        req.getRequestDispatcher("/read-attributes").forward(req, resp);
    }
}