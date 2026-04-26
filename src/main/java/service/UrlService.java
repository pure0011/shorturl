package com.example.shorturl.service;

import com.example.shorturl.entity.UrlMapping;
import com.example.shorturl.repository.UrlMappingRepository;
import com.example.shorturl.util.CodeGenerator;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class UrlService {
    private final UrlMappingRepository repository;

    public UrlService(UrlMappingRepository repository) {
        this.repository = repository;
    }

    public String shorten(String originalUrl) {
        String code;
        do {
            code = CodeGenerator.generate();
        } while (repository.existsByShortCode(code));

        UrlMapping mapping = new UrlMapping();
        mapping.setShortCode(code);
        mapping.setOriginalUrl(originalUrl);
        mapping.setExpiresAt(LocalDateTime.now().plusMonths(1));
        repository.save(mapping);
        return code;
    }

    @Transactional
    public String getOriginalUrlAndIncrementCount(String shortCode) {
        UrlMapping mapping = repository.findByShortCode(shortCode);
        if (mapping == null) {
            throw new RuntimeException("短链接不存在");
        }
        if (mapping.getExpiresAt() != null &&
                mapping.getExpiresAt().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("短链接已过期");
        }
        mapping.setAccessCount(mapping.getAccessCount() + 1);
        repository.save(mapping);
        return mapping.getOriginalUrl();
    }
}