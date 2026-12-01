package com.tcet.day2;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import java.io.IOException;

@WebFilter("/*")
public class LogFilter implements Filter {
    @Override
    public void doFilter(ServletRequest req, ServletResponse resp, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest r = (HttpServletRequest) req;
        long start = System.currentTimeMillis();
        System.out.println("LogFilter Request: " + r.getMethod() + " " + r.getRequestURI());
        chain.doFilter(req, resp);
        System.out.println("LogFilter Took " + (System.currentTimeMillis() - start) + " ms");
    }
}