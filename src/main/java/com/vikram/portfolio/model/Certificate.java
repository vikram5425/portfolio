package com.vikram.portfolio.model;

import jakarta.persistence.*;

@Entity
@Table(name = "certificates")
public class Certificate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private String issuer;

    private String date;

    private String credentialUrl;

    private String imageUrl;

    private String category;

    private String credentialId;

    // Constructors
    public Certificate() {}

    public Certificate(String title, String issuer, String date, String credentialUrl, String imageUrl) {
        this.title = title;
        this.issuer = issuer;
        this.date = date;
        this.credentialUrl = credentialUrl;
        this.imageUrl = imageUrl;
    }

    public Certificate(String title, String issuer, String date, String credentialUrl, String imageUrl,
                       String category, String credentialId) {
        this.title = title;
        this.issuer = issuer;
        this.date = date;
        this.credentialUrl = credentialUrl;
        this.imageUrl = imageUrl;
        this.category = category;
        this.credentialId = credentialId;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getIssuer() { return issuer; }
    public void setIssuer(String issuer) { this.issuer = issuer; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getCredentialUrl() { return credentialUrl; }
    public void setCredentialUrl(String credentialUrl) { this.credentialUrl = credentialUrl; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getCredentialId() { return credentialId; }
    public void setCredentialId(String credentialId) { this.credentialId = credentialId; }
}
