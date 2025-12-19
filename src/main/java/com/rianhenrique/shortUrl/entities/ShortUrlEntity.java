package com.rianhenrique.shortUrl.entities;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Entity(name = "ShortURL")
public class ShortUrlEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String originalUrl;

    @Column(nullable = false,unique = true)
    private String shortCode;

    private Integer clickQuantity;

    private LocalDateTime expirationDate;
}
