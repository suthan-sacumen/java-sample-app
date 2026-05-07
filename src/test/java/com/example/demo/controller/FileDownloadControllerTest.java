package com.example.demo.controller;

import com.example.demo.service.FileService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(FileDownloadController.class)
class FileDownloadControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private FileService fileService;

    @Test
    void shouldDownloadFileSuccessfully() throws Exception {
        String fileId = "123";
        String fileName = "report.pdf";
        byte[] fileContent = "fake-pdf-content".getBytes();
        ByteArrayResource resource = new ByteArrayResource(fileContent);

        when(fileService.getFileAsResource(fileId)).thenReturn(resource);
        when(fileService.getFileName(fileId)).thenReturn(fileName);

        mockMvc.perform(get("/api/files/{id}/download", fileId)
                        .accept(MediaType.APPLICATION_OCTET_STREAM_VALUE))
                .andExpect(status().isOk())
                .andExpect(header().string(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + fileName + "\""))
                .andExpect(header().string(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_OCTET_STREAM_VALUE))
                .andExpect(content().bytes(fileContent));
    }

    @Test
    void shouldReturnNotFoundWhenFileDoesNotExist() throws Exception {
        String fileId = "999";

        when(fileService.getFileAsResource(fileId)).thenReturn(null);

        mockMvc.perform(get("/api/files/{id}/download", fileId))
                .andExpect(status().isNotFound());
    }

    @Test
    void shouldReturnBadRequestWhenIdIsEmpty() throws Exception {
        mockMvc.perform(get("/api/files/ /download")) // space simulates empty id
                .andExpect(status().isBadRequest());
    }
}