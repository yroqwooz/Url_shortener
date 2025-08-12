package com.example.UrlShortener.repository;

import com.example.UrlShortener.entity.UrlPair;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UrlShortRepository extends JpaRepository<UrlPair,Long> {
    Optional<UrlPair> findByShortCode(String shortCode);

    Optional<UrlPair> findByOriginalUrl(String originalUrl);
    boolean existsByOriginalUrl(String originalUrl);

}
