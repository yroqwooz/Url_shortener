package com.example.UrlShortener.controller;

import com.example.UrlShortener.dto.UrlRequest;
import com.example.UrlShortener.service.UrlShortService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.util.Collections;
import java.util.Map;

@RestController
@RequestMapping("/api/url")
public class UrlShortController {

    private final UrlShortService service;

    public UrlShortController(UrlShortService service) {
        this.service = service;
    }

    @GetMapping
    public String hello() {
        return "Hello";
    }

    @GetMapping("/hi")
    public String hi() {
        return "hi";
    }

    @PostMapping("/shorten")
    public ResponseEntity<Map<String, String>> shorten(@RequestBody UrlRequest request) {
        if (request == null || request.originalUrl == null || request.originalUrl.isEmpty()) {
            return ResponseEntity.badRequest().body(Collections.singletonMap("error", "URL is empty"));
        }

        String shortCode = service.GenerateShortFromLong(request.originalUrl);

        String shortUrl = ServletUriComponentsBuilder.fromCurrentContextPath()
                .path("/{code}")
                .buildAndExpand(shortCode)
                .toUriString();

        return ResponseEntity.ok(Collections.singletonMap("shortUrl", shortUrl));
    }
}
