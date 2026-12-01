package com.bookstore.listener;

import com.bookstore.model.Book;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;
import jakarta.servlet.http.HttpSessionEvent;
import jakarta.servlet.http.HttpSessionListener;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@WebListener
public class AppListener implements ServletContextListener, HttpSessionListener {
    private static final AtomicInteger activeUsers = new AtomicInteger(0);

    @Override
    public void contextInitialized(ServletContextEvent e) {
        ServletContext ctx = e.getServletContext();
        List<Book> books = new ArrayList<>();
        books.add(new Book(1, "Head First Java", "Kathy Sierra", 650.0));
        books.add(new Book(2, "Effective Java", "Joshua Bloch", 720.0));
        books.add(new Book(3, "Clean Code", "Robert Martin", 590.0));
        books.add(new Book(4, "Jakarta EE Cookbook", "Elder Moraes", 810.0));
        ctx.setAttribute("catalogue", books);
        ctx.setAttribute("activeUsers", 0);
        ctx.setAttribute("visitCount", new AtomicInteger(0));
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