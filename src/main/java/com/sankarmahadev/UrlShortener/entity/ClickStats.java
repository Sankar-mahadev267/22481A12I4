package com.sankarmahadev.UrlShortener.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class ClickStats {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String shortCode;
    private LocalDateTime clickTime;
    
    public ClickStats() {
    	super();
    }
    
	public ClickStats(Long id, String shortCode, LocalDateTime clickTime) {
		super();
		this.id = id;
		this.shortCode = shortCode;
		this.clickTime = clickTime;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getShortCode() {
		return shortCode;
	}
	public void setShortCode(String shortCode) {
		this.shortCode = shortCode;
	}
	public LocalDateTime getClickTime() {
		return clickTime;
	}
	public void setClickTime(LocalDateTime clickTime) {
		this.clickTime = clickTime;
	}

    
}

