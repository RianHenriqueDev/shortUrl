package com.rianhenrique.shortUrl.controllers;

import com.rianhenrique.shortUrl.entities.ShortUrlEntity;
import com.rianhenrique.shortUrl.services.ShortUrlService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
public class ShortURLController {

    @Autowired private ShortUrlService shortUrlService;

    @PostMapping("/short/url")
    public ResponseEntity<?> createShortUrl(@RequestBody Map<String,String> payloadUrl){
        String url = payloadUrl.get("url");

        System.out.println("URL: " + url);

        ShortUrlEntity shortUrl = this.shortUrlService.shortUrl(url);

        Map<String,String> map = new HashMap<>();

        map.put("original_url",shortUrl.getOriginalUrl());
        map.put("short_url","http://short.local/" + shortUrl.getShortCode());

        return ResponseEntity.ok(map);
    }

    @GetMapping("/{shortCode}")
    public ResponseEntity<?> getShortUrl(@PathVariable("shortCode") String shortCode, HttpServletRequest request){

        try {
            String ip = request.getRemoteAddr();
            String userAgent = request.getHeader("User-Agent");

            String originalUrl = this.shortUrlService.processClick(shortCode, ip, userAgent);

            return ResponseEntity.status(HttpStatus.FOUND).location(URI.create(originalUrl)).build();
        }catch (RuntimeException e){
            return ResponseEntity.status(HttpStatus.GONE).body("O link expirou: " + shortCode);
        }
    }


    @GetMapping("/links")
    public List<ShortUrlEntity> getLinks(@RequestHeader("User-Agent") String userAgent){
        return this.shortUrlService.findAll();
    }

    @DeleteMapping("/links/{shortCode}")
    public ResponseEntity<?> deleteLink(@PathVariable("shortCode") String shortCode){
        this.shortUrlService.deleteShortCode(shortCode);

        return ResponseEntity.ok().body("Link deletado com sucesso!");
    }
}
