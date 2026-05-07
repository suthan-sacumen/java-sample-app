package com.example.demo.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "external-service", url = "${external.api.url}")
public interface ExternalApiClient {

    @GetMapping("/api/data")
    String getData(@RequestParam("id") String id);

    @PostMapping("/api/data")
    String postData(@RequestBody String payload);
}