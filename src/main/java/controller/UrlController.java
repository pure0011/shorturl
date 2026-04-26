package com.example.shorturl.controller;

import com.example.shorturl.service.UrlService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Map;

@RestController
public class UrlController {
    private final UrlService urlService;

    public UrlController(UrlService urlService) {
        this.urlService = urlService;
    }

    @PostMapping("/api/shorten")
    public ResponseEntity<?> shorten(@RequestBody Map<String, String> body) {
        String longUrl = body.get("longUrl");
        if (longUrl == null || longUrl.isBlank()) {
            return ResponseEntity.badRequest().body(Map.of("error", "longUrl 不能为空"));
        }
        String code = urlService.shorten(longUrl);
        String shortUrl = "http://localhost:8080/" + code;
        return ResponseEntity.ok(Map.of("shortUrl", shortUrl, "code", code));
    }

    @GetMapping("/{shortCode}")
    public void redirect(@PathVariable String shortCode,
                         HttpServletResponse response) throws IOException {
        String originalUrl = urlService.getOriginalUrlAndIncrementCount(shortCode);
        response.sendRedirect(originalUrl);
    }
}