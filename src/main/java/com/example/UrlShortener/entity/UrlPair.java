package com.example.UrlShortener.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "url_pairs")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UrlPair {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Size(max = 2048)
    @Column(nullable = false)
    private String originalUrl;

    @NotNull
    @Column(unique = true, nullable = false, length = 10)
    private String shortCode;

    public UrlPair(String shortCode, String longUrl) {
        this.shortCode = shortCode;
        this.originalUrl = longUrl;
    }

    public String getShortCode() {
        return shortCode;
    }

    public String getOriginalUrl() {
        return originalUrl;
    }
}

