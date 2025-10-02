package com.example.gamesite.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "games")
public class Game {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    @Column(length = 2000)
    private String description;
    private String url; // ゲームへのリンクや埋め込み参照
    private boolean published = true;

    // getters/setters
    public Long getId() { return this.id;}
    public void setId(Long id) { this.id = id; }
    
    public String getTitle() { return this.title;}
    public void setTitle(String title) { this.title = title; }
    
    public String getDescription() { return this.description;}
    public void setDescription(String description) { this.description = description; }
    
    public String getUrl() { return this.url;}
    public void setUrl(String url) { this.url = url; }
    
    public boolean getPublished() { return this.published;}
    public void setPublished(boolean published) { this.published = published; }
}
