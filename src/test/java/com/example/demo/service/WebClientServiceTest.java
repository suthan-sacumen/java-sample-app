package com.example.demo.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

/**
 * Unit tests for {@link WebClientService}.
 * <p>
 * Uses Mockito to simulate WebClient interactions and StepVerifier
 * to assert reactive stream behavior.
 */
@ExtendWith(MockitoExtension.class)
class WebClientServiceTest {

    @Mock
    private WebClient webClient;

    @InjectMocks
    private WebClientService webClientService;

    @Test
    void fetchData_shouldReturnExpectedResponse_whenServiceReturnsSuccess() {
        // Prepare mock chain: webClient.get().uri(path).retrieve().bodyToMono(String.class)
        WebClient.RequestHeadersUriSpec<?> uriSpec = mock(WebClient.RequestHeadersUriSpec.class);
        WebClient.RequestHeadersSpec<?> headersSpec = mock(WebClient.RequestHeadersSpec.class);
        WebClient.ResponseSpec responseSpec = mock(WebClient.ResponseSpec.class);

        when(webClient.get()).thenReturn(uriSpec);
        when(uriSpec.uri(anyString())).thenReturn(headersSpec);
        when(headersSpec.retrieve()).thenReturn(responseSpec);
        when(responseSpec.bodyToMono(String.class)).thenReturn(Mono.just("success-response"));

        Mono<String> result = webClientService.fetchData("/api/test");

        StepVerifier.create(result)
                .expectNext("success-response")
                .verifyComplete();

        verify(webClient).get();
        verify(uriSpec).uri("/api/test");
        verify(headersSpec).retrieve();
        verify(responseSpec).bodyToMono(String.class);
    }

    @Test
    void fetchData_shouldPropagateError_whenDownstreamFails() {
        WebClient.RequestHeadersUriSpec<?> uriSpec = mock(WebClient.RequestHeadersUriSpec.class);
        WebClient.RequestHeadersSpec<?> headersSpec = mock(WebClient.RequestHeadersSpec.class);
        WebClient.ResponseSpec responseSpec = mock(WebClient.ResponseSpec.class);

        when(webClient.get()).thenReturn(uriSpec);
        when(uriSpec.uri(anyString())).thenReturn(headersSpec);
        when(headersSpec.retrieve()).thenReturn(responseSpec);
        when(responseSpec.bodyToMono(String.class))
                .thenReturn(Mono.error(new RuntimeException("Service unavailable")));

        Mono<String> result = webClientService.fetchData("/fail");

        StepVerifier.create(result)
                .expectErrorMatches(throwable -> throwable instanceof RuntimeException
                        && throwable.getMessage().equals("Service unavailable"))
                .verify();
    }

    @Test
    void fetchData_shouldPassUriAsIs_NoBaseUrlManipulation() {
        WebClient.RequestHeadersUriSpec<?> uriSpec = mock(WebClient.RequestHeadersUriSpec.class);
        WebClient.RequestHeadersSpec<?> headersSpec = mock(WebClient.RequestHeadersSpec.class);
        WebClient.ResponseSpec responseSpec = mock(WebClient.ResponseSpec.class);

        when(webClient.get()).thenReturn(uriSpec);
        when(uriSpec.uri(anyString())).thenReturn(headersSpec);
        when(headersSpec.retrieve()).thenReturn(responseSpec);
        when(responseSpec.bodyToMono(String.class)).thenReturn(Mono.just("ok"));

        webClientService.fetchData("/external/resource");

        verify(uriSpec).uri("/external/resource");
    }
}