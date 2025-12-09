package com.example.urlshortner.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.example.urlshortner.Entity.UrlData;
import com.example.urlshortner.repository.UrlRepository;

// @Service
// public class UrlService {

//   private final UrlRepository repo;

//   public UrlService(UrlRepository repo) {
//     this.repo = repo;
//   }

//   public String createShortUrl(String originalUrl) {
//     String shortCode = UUID.randomUUID().toString().substring(0, 6);

//     UrlData data = new UrlData(shortCode, originalUrl);
//     repo.save(data);

//     return shortCode;
//   }

//   public String getOriginalUrl(String shortCode) {
//     return repo.findById(shortCode)
//         .orElseThrow(() -> new RuntimeException("URL not found"))
//         .getOriginalUrl();
//   }
// }

@Service
public class UrlService {

  private final UrlRepository repo;

  public UrlService(UrlRepository repo) {
    this.repo = repo;
  }

  // Create short URL with expiry
  public String createShortUrl(String originalUrl, int expiryMinutes) {
    String shortCode = UUID.randomUUID().toString().substring(0, 8);

    LocalDateTime now = LocalDateTime.now();
    LocalDateTime expiry = now.plusMinutes(expiryMinutes);

    UrlData url = new UrlData(null, shortCode, originalUrl, now, expiry);
    repo.save(url);

    return shortCode;
  }

  // Get original URL after checking expiry
  public Optional<String> getOriginalUrl(String shortCode) {
    Optional<UrlData> url = repo.findByShortCode(shortCode);

    if (url.isEmpty())
      return Optional.empty();

    // check expired
    if (url.get().getExpireAt().isBefore(LocalDateTime.now())) {
      return Optional.of("EXPIRED");
    }

    return Optional.of(url.get().getOriginalUrl());
  }
}