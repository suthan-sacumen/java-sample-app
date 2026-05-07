package com.example.demo.filter;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.util.ContentCachingRequestWrapper;
import org.springframework.web.util.ContentCachingResponseWrapper;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.UUID;

/**
 * A servlet filter that logs incoming HTTP requests and outgoing responses.
 * It wraps the request and response to allow reading the body multiple times,
 * and adds a unique request ID to the MDC for log correlation.
 */
@Component
@Order(1)
public class RequestResponseLoggingFilter implements Filter {

    private static final Logger LOG = LoggerFactory.getLogger(RequestResponseLoggingFilter.class);
    private static final String REQUEST_ID_HEADER = "X-Request-ID";
    private static final String MDC_REQUEST_ID_KEY = "requestId";

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        if (!(request instanceof HttpServletRequest) || !(response instanceof HttpServletResponse)) {
            chain.doFilter(request, response);
            return;
        }

        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;

        // Wrap request and response to cache content
        ContentCachingRequestWrapper wrappedRequest = new ContentCachingRequestWrapper(httpRequest);
        ContentCachingResponseWrapper wrappedResponse = new ContentCachingResponseWrapper(httpResponse);

        // Generate or propagate request ID
        String requestId = httpRequest.getHeader(REQUEST_ID_HEADER);
        if (requestId == null || requestId.isBlank()) {
            requestId = UUID.randomUUID().toString();
        }
        MDC.put(MDC_REQUEST_ID_KEY, requestId);
        wrappedResponse.setHeader(REQUEST_ID_HEADER, requestId);

        long startTime = System.currentTimeMillis();
        try {
            LOG.info("Incoming request: method={}, uri={}, query={}, remoteAddr={}",
                    httpRequest.getMethod(),
                    httpRequest.getRequestURI(),
                    httpRequest.getQueryString() != null ? httpRequest.getQueryString() : "",
                    httpRequest.getRemoteAddr());
            logHeaders(httpRequest);

            chain.doFilter(wrappedRequest, wrappedResponse);

            long duration = System.currentTimeMillis() - startTime;
            int status = wrappedResponse.getStatus();
            LOG.info("Outgoing response: status={}, duration={}ms", status, duration);
            logResponseBody(wrappedResponse);
        } catch (Exception e) {
            LOG.error("Exception during request processing: {}", e.getMessage(), e);
            throw e;
        } finally {
            // Ensure response body is written back to the client
            wrappedResponse.copyBodyToResponse();
            MDC.remove(MDC_REQUEST_ID_KEY);
        }
    }

    private void logHeaders(HttpServletRequest request) {
        StringBuilder headers = new StringBuilder();
        var headerNames = request.getHeaderNames();
        while (headerNames.hasMoreElements()) {
            String name = headerNames.nextElement();
            String value = request.getHeader(name);
            // Mask sensitive headers if needed
            headers.append(name).append("=").append(value).append(", ");
        }
        if (headers.length() > 0) {
            headers.setLength(headers.length() - 2); // remove trailing comma
        }
        LOG.debug("Request headers: [{}]", headers);
    }

    private void logResponseBody(ContentCachingResponseWrapper response) {
        byte[] content = response.getContentAsByteArray();
        if (content.length > 0) {
            String body = new String(content, StandardCharsets.UTF_8);
            LOG.debug("Response body: {}", body);
        }
    }
}