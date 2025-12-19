package com.rianhenrique.shortUrl.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CurrentTimestamp;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@Entity(name = "AcessLog")
public class AcessLogEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "short_id")
    private ShortUrlEntity shortUrl;

    private String ipAddress;
    private String userAgent;
    @CurrentTimestamp
    private LocalDateTime timestamp;
}
