package com.example.urlshortner.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.urlshortner.Service.UrlService;

// @RestController
// public class UrlController {

//   private final UrlService service;

//   public UrlController(UrlService service) {
//     this.service = service;
//   }

//   @PostMapping("/shorten")
//   public String createShortUrl(@RequestParam String url) {
//     return "Your short URL: http://localhost:8080/" + service.createShortUrl(url);
//   }

//   @GetMapping("/{code}")
//   public ResponseEntity<Void> redirect(@PathVariable String code) {
//     String originalUrl = service.getOriginalUrl(code);
//     HttpHeaders headers = new HttpHeaders();
//     headers.set("Location", originalUrl);
//     return new ResponseEntity<>(headers, HttpStatus.FOUND);
//   }
// }

@RestController
@RequestMapping("/api/url")
public class UrlController {

  private final UrlService service;

  public UrlController(UrlService service) {
    this.service = service;
  }

  // Create short URL
  @PostMapping("/shorten")
  public ResponseEntity<?> createShortUrl(
      @RequestParam String url,
      @RequestParam(defaultValue = "60") int expiryMinutes) {
    String shortCode = service.createShortUrl(url, expiryMinutes);
    return ResponseEntity.ok("Short URL: http://localhost:8080/api/url/" + shortCode);
  }

  // Redirect or return original URL
  @GetMapping("/{shortCode}")
  public ResponseEntity<?> redirect(@PathVariable String shortCode) {
    var result = service.getOriginalUrl(shortCode);

    if (result.isEmpty())
      return ResponseEntity.badRequest().body("Invalid short code!");

    if (result.get().equals("EXPIRED"))
      return ResponseEntity.status(410).body("URL Expired!");

    return ResponseEntity
        .status(302)
        .header("Location", result.get())
        .build();
  }
}