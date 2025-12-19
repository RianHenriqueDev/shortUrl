package com.rianhenrique.shortUrl.utils;

import com.rianhenrique.shortUrl.repositories.ShortUrlRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class ShortURLScheduler {

    @Autowired private ShortUrlRepository shortUrlRepository;

    @Scheduled(cron = "0 0 1 * * ?")
    @Transactional
    public void run(){
        System.out.println("Iniciando a limpeza dos Links Expirados.");

        LocalDateTime now = LocalDateTime.now();

        shortUrlRepository.deleteByExpirationDateBefore(now);

        System.out.println("Finalizado a limpeza dos Links Expirados em: " + now);
    }
}
