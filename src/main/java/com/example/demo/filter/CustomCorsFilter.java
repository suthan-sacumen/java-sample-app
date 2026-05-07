package com.example.demo.filter;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

@Component
@Order(Ordered.HIGHEST_PRECEDENCE)
public class CustomCorsFilter implements Filter {

    private static final Logger log = LoggerFactory.getLogger(CustomCorsFilter.class);

    @Value("${cors.allowed.origins:http://localhost:3000}")
    private String allowedOrigins;

    @Value("${cors.allowed.methods:GET,POST,PUT,DELETE,OPTIONS}")
    private String allowedMethods;

    @Value("${cors.allowed.headers:Content-Type,Authorization}")
    private String allowedHeaders;

    @Value("${cors.allow.credentials:true}")
    private boolean allowCredentials;

    @Value("${cors.max.age:3600}")
    private long maxAge;

    private List<String> allowedOriginList;
    private List<String> allowedMethodList;
    private List<String> allowedHeaderList;

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        this.allowedOriginList = Arrays.asList(allowedOrigins.split(","));
        this.allowedMethodList = Arrays.asList(allowedMethods.split(","));
        this.allowedHeaderList = Arrays.asList(allowedHeaders.split(","));
        log.info("CustomCorsFilter initialized with allowed origins: {}, methods: {}, headers: {}, credentials: {}, maxAge: {}",
                allowedOriginList, allowedMethodList, allowedHeaderList, allowCredentials, maxAge);
    }

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain)
            throws IOException, ServletException {

        HttpServletRequest request = (HttpServletRequest) servletRequest;
        HttpServletResponse response = (HttpServletResponse) servletResponse;

        String origin = request.getHeader("Origin");

        if (origin != null) {
            if (isOriginAllowed(origin)) {
                response.setHeader("Access-Control-Allow-Origin", allowCredentials ? origin : "*");
                response.setHeader("Access-Control-Allow-Credentials", String.valueOf(allowCredentials));
                response.setHeader("Access-Control-Max-Age", String.valueOf(maxAge));

                if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
                    response.setHeader("Access-Control-Allow-Methods", String.join(",", allowedMethodList));
                    response.setHeader("Access-Control-Allow-Headers", String.join(",", allowedHeaderList));
                    response.setStatus(HttpServletResponse.SC_OK);
                    return;
                }
            } else {
                if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
                    response.setStatus(HttpServletResponse.SC_FORBIDDEN);
                    return;
                }
            }
        }

        filterChain.doFilter(request, response);
    }

    private boolean isOriginAllowed(String origin) {
        if (allowedOriginList.contains("*")) {
            return true;
        }
        String normalizedOrigin = origin.endsWith("/") ? origin.substring(0, origin.length() - 1) : origin;
        return allowedOriginList.stream().anyMatch(o -> {
            String normalized = o.endsWith("/") ? o.substring(0, o.length() - 1) : o;
            return normalized.equalsIgnoreCase(normalizedOrigin);
        });
    }

    @Override
    public void destroy() {
        // No resources to release
    }
}