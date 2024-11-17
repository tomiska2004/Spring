package edu.bbte.idde.snim2308.filter;


import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebFilter("/events-page")
public class LoginFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
    }

    @Override
    public void doFilter(jakarta.servlet.ServletRequest request,
                         jakarta.servlet.ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;

        // Check if the response is an instance of HttpServletResponse before casting
        if (response instanceof HttpServletResponse) {
            HttpServletResponse resp = (HttpServletResponse) response;

            if (req.getSession().getAttribute("user") == null) {
                // If not logged in, redirect to the login page
                resp.sendRedirect("login.jsp");
            } else {
                // If logged in, continue with the request processing
                chain.doFilter(request, response);
            }
        } else {
            // Handle the case where response is not an HttpServletResponse
            throw new ServletException("Expected HttpServletResponse, but got: " + response.getClass().getName());
        }
    }


    @Override
    public void destroy() {
    }
}
