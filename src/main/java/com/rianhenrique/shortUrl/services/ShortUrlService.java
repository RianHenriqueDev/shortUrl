package com.rianhenrique.shortUrl.services;

import com.rianhenrique.shortUrl.entities.AcessLogEntity;
import com.rianhenrique.shortUrl.entities.ShortUrlEntity;
import com.rianhenrique.shortUrl.repositories.AcessLogRepository;
import com.rianhenrique.shortUrl.repositories.ShortUrlRepository;
import com.rianhenrique.shortUrl.utils.EntityException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class ShortUrlService {

    @Autowired
    private AcessLogRepository acessLogRepository;

    @Autowired
    private ShortUrlRepository shortUrlRepository;

    public ShortUrlEntity shortUrl(String originalUrl) {

        String randomShortCode = UUID.randomUUID().toString().substring(0,6);

        ShortUrlEntity shortUrlEntity = new ShortUrlEntity();
        shortUrlEntity.setOriginalUrl(originalUrl);
        shortUrlEntity.setShortCode(randomShortCode);
        shortUrlEntity.setExpirationDate(LocalDateTime.now().plusHours(24));
        shortUrlEntity.setClickQuantity(0);
        return this.shortUrlRepository.save(shortUrlEntity);
    }

    public String processClick(String shortCode, String ip, String userAgent){

        ShortUrlEntity shortEntity = this.shortUrlRepository.findByShortCode(shortCode).orElseThrow(()-> new EntityException("Link não encontrado na base!", HttpStatus.NOT_FOUND));

        if(LocalDateTime.now().isAfter(shortEntity.getExpirationDate())){
            throw new EntityException("Este link expirou e não está mais disponível.", HttpStatus.BAD_REQUEST);
        }

        shortEntity.setClickQuantity(shortEntity.getClickQuantity() + 1);
        this.shortUrlRepository.save(shortEntity);

        AcessLogEntity  acessLogEntity = new AcessLogEntity();
        acessLogEntity.setIpAddress(ip);
        acessLogEntity.setUserAgent(userAgent);
        this.acessLogRepository.save(acessLogEntity);

        return shortEntity.getOriginalUrl();
    }

    public List<ShortUrlEntity> findAll(){
        return this.shortUrlRepository.findAll();
    }

    public void deleteShortCode(String shortCode){

        ShortUrlEntity shortUrl = this.shortUrlRepository.findByShortCode(shortCode).orElseThrow(()-> new EntityException("Link não encontrado na base!", HttpStatus.NOT_FOUND));

        this.shortUrlRepository.delete(shortUrl);
    }
}
