package com.sankarmahadev.UrlShortener.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sankarmahadev.UrlShortener.entity.ClickStats;

public interface ClickStatsRepository extends JpaRepository<ClickStats, Long> {
    List<ClickStats> findByShortCode(String shortCode);
}
