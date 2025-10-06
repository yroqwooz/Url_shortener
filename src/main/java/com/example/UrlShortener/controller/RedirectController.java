package com.example.UrlShortener.controller;

import com.example.UrlShortener.service.UrlShortService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RedirectController {

    private final UrlShortService service;

    public RedirectController(UrlShortService service) {
        this.service = service;
    }

    @GetMapping("/{shortCode}")
    public ResponseEntity<?> redirectToOriginal(@PathVariable String shortCode) {
        return service.findOriginalUrl(shortCode)
                .map(originalUrl -> ResponseEntity.status(302)
                        .header("Location", originalUrl)
                        .build())
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
