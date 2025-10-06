package com.example.UrlShortener.service;

import com.example.UrlShortener.entity.UrlPair;
import com.example.UrlShortener.repository.UrlShortRepository;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.util.Optional;

@Service
public class UrlShortService {

    private final UrlShortRepository repository;
    private static final String ALPHANUM = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private static final int SHORT_CODE_LENGTH = 8;
    private static final SecureRandom random = new SecureRandom();

    public UrlShortService(UrlShortRepository repository) {
        this.repository = repository;
    }

    public String GenerateShortFromLong(String urlLong) {
        if (!urlLong.startsWith("http://") && !urlLong.startsWith("https://")) {
            urlLong = "http://" + urlLong;
        }

        Optional<UrlPair> existing = repository.findByOriginalUrl(urlLong);
        if (existing.isPresent()) {
            return existing.get().getShortCode();
        }

        String shortCode;
        do {
            shortCode = generateRandomCode();
        } while (repository.findByShortCode(shortCode).isPresent());

        UrlPair urlPair = new UrlPair(shortCode, urlLong);
        repository.save(urlPair);

        return shortCode;
    }

    private String generateRandomCode() {
        StringBuilder sb = new StringBuilder(SHORT_CODE_LENGTH);
        for (int i = 0; i < SHORT_CODE_LENGTH; i++) {
            sb.append(ALPHANUM.charAt(random.nextInt(ALPHANUM.length())));
        }
        return sb.toString();
    }

    public Optional<String> findOriginalUrl(String shortCode) {
        return repository.findByShortCode(shortCode)
                .map(UrlPair::getOriginalUrl);
    }
}
