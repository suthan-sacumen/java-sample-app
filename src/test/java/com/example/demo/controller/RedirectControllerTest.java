package com.example.demo.controller;

import com.example.demo.service.RedirectService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Optional;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(RedirectController.class)
class RedirectControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private RedirectService redirectService;

    @Test
    void shouldRedirectToLongUrlWhenShortCodeExists() throws Exception {
        String shortCode = "abc123";
        String longUrl = "https://example.com/very-long-url";

        when(redirectService.resolveShortCode(shortCode)).thenReturn(Optional.of(longUrl));

        mockMvc.perform(get("/api/redirect/{shortCode}", shortCode))
                .andExpect(status().isFound())
                .andExpect(header().string("Location", longUrl));
    }

    @Test
    void shouldReturnNotFoundWhenShortCodeDoesNotExist() throws Exception {
        String shortCode = "nonexistent";

        when(redirectService.resolveShortCode(shortCode)).thenReturn(Optional.empty());

        mockMvc.perform(get("/api/redirect/{shortCode}", shortCode))
                .andExpect(status().isNotFound());
    }

    @Test
    void shouldReturnBadRequestWhenShortCodeIsBlank() throws Exception {
        String shortCode = "   ";

        mockMvc.perform(get("/api/redirect/{shortCode}", shortCode))
                .andExpect(status().isBadRequest());
    }
}