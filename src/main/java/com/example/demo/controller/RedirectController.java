package com.example.demo.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@Controller
public class RedirectController {

    private static final Logger logger = LoggerFactory.getLogger(RedirectController.class);

    @GetMapping("/redirect")
    public void redirectPage(@RequestParam("url") String url, HttpServletResponse response) throws IOException {
        // SACUFORGE-FINDING: CWE-601
        response.sendRedirect(url);
    }
}