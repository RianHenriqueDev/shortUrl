package com.rianhenrique.shortUrl.controllers;

import com.rianhenrique.shortUrl.repositories.ShortUrlRepository;
import com.rianhenrique.shortUrl.services.ShortUrlService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller // Note que NÃO é RestController
public class WebsiteController {

    @Autowired
    private ShortUrlService shortUrlService;

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("links", this.shortUrlService.findAll());
        return "index";
    }

    @PostMapping("/web/shorten")
    public String shortenUrl(@RequestParam("originalUrl") String originalUrl) {
        this.shortUrlService.shortUrl(originalUrl);
        return "redirect:/";
    }
}
