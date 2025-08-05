package com.sankarmahadev.UrlShortener.controller;

import java.net.URI;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.sankarmahadev.UrlShortener.entity.Url;
import com.sankarmahadev.UrlShortener.service.UrlServiceImpl;

@RestController
public class UrlController {

    @Autowired
    private UrlServiceImpl urlServiceImpl;

    @PostMapping("/shorturls")
    public ResponseEntity<?> shortenUrl(@RequestBody Url url) {
        Url newUrl = urlServiceImpl.createShortUrl(url);
        String fullShortUrl = "http://localhost:8080/" + newUrl.getShortCode();

        return ResponseEntity.ok(Map.of(
            "shortlink", fullShortUrl,
            "expiry", newUrl.getExpiry()
        ));
    }

    @GetMapping("/{shortCode}")
    public ResponseEntity<Void> redirect(@PathVariable String shortCode) {
        String originalUrl = urlServiceImpl.getOriginalUrl(shortCode);
        return ResponseEntity.status(HttpStatus.FOUND)
                .location(URI.create(originalUrl))
                .build();
    }

    @GetMapping("/stats/:{shortCode}")
    public ResponseEntity<?> getStats(@PathVariable String shortCode) {
        return ResponseEntity.ok(urlServiceImpl.getStats(shortCode));
    }
}

