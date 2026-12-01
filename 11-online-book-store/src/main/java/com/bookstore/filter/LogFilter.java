package com.bookstore.filter;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import java.io.IOException;

public class LogFilter implements Filter {
    @Override
    public void doFilter(ServletRequest req, ServletResponse resp, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest r = (HttpServletRequest) req;
        long start = System.currentTimeMillis();
        System.out.println("[BookStore] " + r.getMethod() + " " + r.getRequestURI());
        chain.doFilter(req, resp);
        System.out.println("[BookStore] Completed in " + (System.currentTimeMillis() - start) + " ms");
    }
}