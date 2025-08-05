package com.sankarmahadev.UrlShortener.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Url {
    @Id
    private String shortCode;

    private String url;

    private LocalDateTime createdAt;
    
    private int validity;
    
    private LocalDateTime expiry;
    
    public Url() {
    	super();
    }

    

	public Url(String shortCode, String url, LocalDateTime createdAt, int validity, LocalDateTime expiry) {
		super();
		this.shortCode = shortCode;
		this.url = url;
		this.createdAt = createdAt;
		this.validity = validity;
		this.expiry = expiry;
	}



	public String getShortCode() {
		return shortCode;
	}

	public void setShortCode(String shortCode) {
		this.shortCode = shortCode;
	}

	public String getUrl() {
		return url;
	}

	public void setUrl(String url) {
		this.url = url;
	}

	public int getValidity() {
		return validity;
	}



	public void setValidity(int validity) {
		this.validity = validity;
	}

	public LocalDateTime getExpiry() {
		return expiry;
	}

	public void setExpiry(LocalDateTime expiry) {
		this.expiry = expiry;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	

    
}