package com.sankarmahadev.UrlShortener.service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sankarmahadev.UrlShortener.entity.ClickStats;
import com.sankarmahadev.UrlShortener.entity.Url;
import com.sankarmahadev.UrlShortener.repository.ClickStatsRepository;
import com.sankarmahadev.UrlShortener.repository.UrlRepository;

@Service
public class UrlServiceImpl implements UrlService{

    @Autowired
    private UrlRepository urlRepository;

    @Autowired
    private ClickStatsRepository clickStatsRepository;

    public Url createShortUrl(Url url) {
        
        LocalDateTime now = LocalDateTime.now();
        int validity = (url.getValidity() > 0) ? url.getValidity() : 30;
        LocalDateTime expiryTime = now.plusMinutes(validity); 
        
        url.setCreatedAt(now);
        url.setExpiry(expiryTime);
        return urlRepository.save(url);
    }


    @Override
    public String getOriginalUrl(String shortCode) {
        Url url = urlRepository.findById(shortCode).orElseThrow(() -> new RuntimeException("URL not found"));
        if (url.getExpiry().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("URL expired");
        }
        ClickStats click = new ClickStats();
        click.setShortCode(shortCode);
        click.setClickTime(LocalDateTime.now());
        clickStatsRepository.save(click);

        return url.getUrl();
    }

    @Override
    public Map<String, Object> getStats(String shortCode) {
        Url url = urlRepository.findById(shortCode).orElseThrow(() -> new RuntimeException("URL not found"));
        List<ClickStats> clicks = clickStatsRepository.findByShortCode(shortCode);

        Map<String, Object> stats = new HashMap<>();
        stats.put("originalUrl", url.getUrl());
        stats.put("createdAt", url.getCreatedAt());
        stats.put("expiryAt", url.getExpiry());
        stats.put("clickCount", clicks.size());
        stats.put("clickTimestamps", clicks.stream().map(ClickStats::getClickTime).toList());

        return stats;
    }
    
    private String generateRandomCode() {
		return UUID.randomUUID().toString().substring(0, 6);
	}
  
}
