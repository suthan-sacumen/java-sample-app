package com.example.demo.filter;

import org.slf4j.MDC;
import org.springframework.core.annotation.Order;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.UUID;

/**
 * Servlet filter that ensures every incoming HTTP request has a unique trace
 * identifier associated with it.  The trace ID is placed into the SLF4J
 * {@link MDC} under the key {@value #TRACE_ID_KEY} so that all log statements
 * emitted during request processing automatically include it.
 *
 * <p>The filter accepts an optional {@code X-Trace-Id} request header.  When
 * present the value is used as-is; otherwise a new random UUID is generated.
 * The same trace ID is also echoed back to the caller in the
 * {@code X-Trace-Id} response header for client-side correlation.</p>
 */
@Component
@Order(1)
public class CustomTraceIdFilter extends OncePerRequestFilter {

    /** MDC key under which the trace identifier is stored. */
    public static final String TRACE_ID_KEY = "traceId";

    /** HTTP header name used for both inbound and outbound trace propagation. */
    public static final String TRACE_ID_HEADER = "X-Trace-Id";

    @Override
    protected void doFilterInternal(@NonNull HttpServletRequest request,
                                    @NonNull HttpServletResponse response,
                                    @NonNull FilterChain filterChain)
            throws ServletException, IOException {

        String traceId = resolveTraceId(request);

        try {
            MDC.put(TRACE_ID_KEY, traceId);
            response.setHeader(TRACE_ID_HEADER, traceId);

            filterChain.doFilter(request, response);
        } finally {
            MDC.remove(TRACE_ID_KEY);
        }
    }

    /**
     * Determines the trace identifier for the current request.
     *
     * <p>Precedence:
     * <ol>
     *   <li>Value of the {@code X-Trace-Id} request header, if present and
     *       non-blank.</li>
     *   <li>A newly generated random UUID (v4).</li>
     * </ol>
     *
     * @param request the incoming HTTP request
     * @return a non-null, non-empty trace identifier string
     */
    private String resolveTraceId(HttpServletRequest request) {
        String headerValue = request.getHeader(TRACE_ID_HEADER);
        if (headerValue != null && !headerValue.trim().isEmpty()) {
            return headerValue.trim();
        }
        return UUID.randomUUID().toString();
    }
}