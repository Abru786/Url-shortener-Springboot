package com.example.urlshortner.Service;

import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.example.urlshortner.Entity.UrlData;
import com.example.urlshortner.repository.UrlRepository;

@Service
public class UrlService {

  private final UrlRepository repository;

  public UrlService(UrlRepository repository) {
    this.repository = repository;
  }

  public String shortenUrl(String originalUrl, int expiryMinutes) {
    String shortCode = UUID.randomUUID().toString().substring(0, 8);

    UrlData urlData = new UrlData(
        null,
        shortCode,
        originalUrl,
        LocalDateTime.now(),
        LocalDateTime.now().plusMinutes(expiryMinutes));

    repository.save(urlData);
    return shortCode;
  }

  public UrlData getUrl(String shortCode) {
    return repository.findByShortCode(shortCode).orElse(null);
  }
}
