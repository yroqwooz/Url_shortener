package com.example.UrlShortener.controller;

import com.example.UrlShortener.dto.UrlRequest;
import com.example.UrlShortener.service.UrlShortService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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
    public ResponseEntity<String> ShortUrl(@RequestBody UrlRequest request) {
        if (request == null || request.originalUrl == null || request.originalUrl.isEmpty()) {
            return ResponseEntity.badRequest().body("URL is empty");
        }
        String shortCode = service.GenerateShortFromLong(request.originalUrl);
        return ResponseEntity.ok(shortCode);
    }

//    @GetMapping("/{shortCode}")
//    public ResponseEntity<Object> redirectToOriginal(@PathVariable String shortCode) {
//        return service.findOriginalUrl(shortCode)
//                .map(originalUrl -> ResponseEntity.status(302)
//                        .header("Location", originalUrl)
//                        .build())
//                        .orElseGet(() -> ResponseEntity.notFound().build());
//    }
}
