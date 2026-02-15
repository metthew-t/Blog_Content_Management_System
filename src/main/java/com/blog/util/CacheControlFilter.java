package com.blog.util;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

// @WebFilter("/*")
public class CacheControlFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;
        String uri = httpRequest.getRequestURI();

        if (uri.contains("/assets/") || uri.endsWith(".css") || uri.endsWith(".js") ||
                uri.endsWith(".png") || uri.endsWith(".jpg") || uri.endsWith(".jpeg") ||
                uri.endsWith(".gif") || uri.endsWith(".svg") || uri.endsWith(".ico") ||
                uri.endsWith(".woff") || uri.endsWith(".woff2")) {

            // Cache static assets for 1 year
            httpResponse.setHeader("Cache-Control", "public, max-age=31536000, immutable");
        } else if (uri.endsWith(".html") || uri.contains("/api/")) {
            // Do not cache sensitive or dynamic content
            httpResponse.setHeader("Cache-Control", "no-store, no-cache, must-revalidate, max-age=0");
            httpResponse.setHeader("Pragma", "no-cache");
        }

        chain.doFilter(request, response);
    }

    @Override
    public void destroy() {
    }
}
