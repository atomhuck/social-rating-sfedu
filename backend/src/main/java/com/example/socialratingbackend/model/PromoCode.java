package com.example.socialratingbackend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "promo_codes")
public class PromoCode {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String code;
    private int points;

    @Column(name = "is_active")
    private boolean isActive = true;

    public PromoCode() {}

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public int getPoints() { return points; }
    public void setPoints(int points) { this.points = points; }
    public boolean isActive() { return isActive; }
    public void setActive(boolean active) { isActive = active; }
}
