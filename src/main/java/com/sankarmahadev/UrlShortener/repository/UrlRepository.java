package com.sankarmahadev.UrlShortener.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sankarmahadev.UrlShortener.entity.Url;

public interface UrlRepository extends JpaRepository<Url, String> {
	
}
