package com.ecommerce.inventoryservice.config;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class GatewayHeaderFilter implements Filter {

    public static final String CORRELATION_ID_HEADER = "correlation-id";
    public static final String USER_ID_HEADER = "x-user-id";
    public static final String USER_ROLE_HEADER = "x-user-role";

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;

        String correlationId = req.getHeader(CORRELATION_ID_HEADER);
        String userId = req.getHeader(USER_ID_HEADER);
        String userRole = req.getHeader(USER_ROLE_HEADER);

        if (correlationId != null) {
            MDC.put("correlation-id", correlationId);
        }
        if (userId != null) {
            req.setAttribute("currentUserId", userId);
        }
        if (userRole != null) {
            req.setAttribute("currentUserRole", userRole);
        }

        try {
            chain.doFilter(request, response);
        } finally {
            MDC.clear();
        }
    }
}