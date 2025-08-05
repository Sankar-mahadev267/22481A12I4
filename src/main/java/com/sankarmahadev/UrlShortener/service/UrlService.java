package com.sankarmahadev.UrlShortener.service;

import java.util.Map;

import com.sankarmahadev.UrlShortener.entity.Url;

public interface UrlService {

	public Url createShortUrl(Url url);
	public String getOriginalUrl(String shortCode);
	public Map<String, Object> getStats(String shortCode);
	
}
