package com.tcet.day2;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;
import jakarta.servlet.http.HttpSessionEvent;
import jakarta.servlet.http.HttpSessionListener;
import java.util.Date;
import java.util.concurrent.atomic.AtomicInteger;

@WebListener
public class AppListener implements ServletContextListener, HttpSessionListener {
    private static final AtomicInteger activeUsers = new AtomicInteger(0);

    @Override
    public void contextInitialized(ServletContextEvent e) {
        e.getServletContext().setAttribute("appStarted", new Date());
        e.getServletContext().setAttribute("activeUsers", 0);
    }

    @Override
    public void sessionCreated(HttpSessionEvent e) {
        e.getSession().getServletContext().setAttribute("activeUsers", activeUsers.incrementAndGet());
    }

    @Override
    public void sessionDestroyed(HttpSessionEvent e) {
        e.getSession().getServletContext().setAttribute("activeUsers", activeUsers.decrementAndGet());
    }
}