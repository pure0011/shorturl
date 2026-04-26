package com.example.shorturl.repository;

import com.example.shorturl.entity.UrlMapping;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UrlMappingRepository extends JpaRepository<UrlMapping, Long> {
    UrlMapping findByShortCode(String shortCode);
    boolean existsByShortCode(String shortCode);
}