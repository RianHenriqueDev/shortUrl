package com.rianhenrique.shortUrl.repositories;

import com.rianhenrique.shortUrl.entities.ShortUrlEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

public interface ShortUrlRepository extends JpaRepository<ShortUrlEntity, Long> {

    Optional<ShortUrlEntity> findByOriginalUrl(String originalUrl);
    Optional<ShortUrlEntity> findByShortCode(String shortCode);
    Optional<ShortUrlEntity> findById(Long id);

    void deleteByExpirationDateBefore(LocalDateTime date);

}

