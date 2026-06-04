package com.rayaine.URL_Shortener.model;


import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "urls")
public class Url {
    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "original_url" ,nullable = false)
    private String originalUrl;
    @Column(name = "short_code" ,unique = true ,nullable = false)
    private String shortCode;
    private int clicks;
    private LocalDateTime createdAt;

    public Long getId() {
        return this.id;
    }
    public String getOriginalUrl() {
        return this.originalUrl;
    }

    public String getShortCode() {
        return this.shortCode;
    }

    public int getClicks() {
        return this.clicks;
    }

    public LocalDateTime getCreatedAt(){
        return this.createdAt;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setOriginalUrl(String originalUrl) {
        this.originalUrl = originalUrl;
    }

    public void setShortCode(String shortCode) {
        this.shortCode = shortCode;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public void setClicks(int clicks) {
        this.clicks = clicks;
    }
}
