package com.example.urlshortner.Controller;

import java.time.LocalDateTime;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.urlshortner.Entity.UrlData;
import com.example.urlshortner.Service.UrlService;

@RestController
@RequestMapping("/api/url")
public class UrlController {

  private final UrlService service;

  public UrlController(UrlService service) {
    this.service = service;
  }

  @PostMapping("/shorten")
  public ResponseEntity<String> shorten(
      @RequestParam String url,
      @RequestParam(defaultValue = "60") int expiryMinutes) {

    String code = service.shortenUrl(url, expiryMinutes);
    return ResponseEntity.ok("http://localhost:8080/api/url/" + code);
  }

  @GetMapping("/{code}")
  public ResponseEntity<?> redirect(@PathVariable String code) {
    UrlData data = service.getUrl(code);

    if (data == null) {
      return ResponseEntity.badRequest().body("Invalid URL");
    }

    if (data.getExpireAt().isBefore(LocalDateTime.now())) {
      return ResponseEntity.status(410).body("URL Expired");
    }

    return ResponseEntity.status(302)
        .header("Location", data.getOriginalUrl())
        .build();
  }
}
