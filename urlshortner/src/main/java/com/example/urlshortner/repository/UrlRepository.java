package com.example.urlshortner.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.urlshortner.Entity.UrlData;

public interface UrlRepository extends JpaRepository<UrlData, Long> {

  Optional<UrlData> findByShortCode(String shortCode);
}
