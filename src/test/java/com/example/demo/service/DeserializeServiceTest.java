package com.example.demo.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Objects;

@ExtendWith(MockitoExtension.class)
class DeserializeServiceTest {

    @Mock
    private ObjectMapper objectMapper;

    @InjectMocks
    private DeserializeService deserializeService;

    @Test
    void deserialize_validJson_returnsExpectedObject() throws Exception {
        String json = "{\"name\":\"test\"}";
        TestDto expected = new TestDto("test");
        when(objectMapper.readValue(json, TestDto.class)).thenReturn(expected);

        TestDto actual = deserializeService.deserialize(json, TestDto.class);

        assertNotNull(actual);
        assertEquals(expected, actual);
        verify(objectMapper, times(1)).readValue(json, TestDto.class);
    }

    @Test
    void deserialize_invalidJson_throwsJsonProcessingException() throws Exception {
        String json = "invalid";
        when(objectMapper.readValue(json, TestDto.class))
                .thenThrow(new JsonProcessingException("Simulated parse error") {});

        assertThrows(JsonProcessingException.class,
                () -> deserializeService.deserialize(json, TestDto.class));
        verify(objectMapper, times(1)).readValue(json, TestDto.class);
    }

    @Test
    void deserialize_nullJson_throwsIllegalArgumentException() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> deserializeService.deserialize(null, TestDto.class));
        assertTrue(exception.getMessage().contains("json must not be null"));
        verifyNoInteractions(objectMapper);
    }

    @Test
    void deserialize_nullTargetClass_throwsIllegalArgumentException() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> deserializeService.deserialize("{}", null));
        assertTrue(exception.getMessage().contains("targetClass must not be null"));
        verifyNoInteractions(objectMapper);
    }

    // Simple DTO for test scenarios
    static class TestDto {
        private String name;

        public TestDto() {
        }

        public TestDto(String name) {
            this.name = name;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            TestDto testDto = (TestDto) o;
            return Objects.equals(name, testDto.name);
        }

        @Override
        public int hashCode() {
            return Objects.hash(name);
        }
    }
}