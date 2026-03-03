package com.example.demo;

import jakarta.persistence.*;
import java.time.LocalDateTime;


@Entity
@Table(name = "reviews")
public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long productId;

    @Column(nullable = false)
    private Long userId;

    @Column(nullable = false)
    private int rating; // 1–5

    private boolean qualityGood;
    private boolean durable;
    private boolean attractiveDesign;
    private boolean sizeAccurate;
    private boolean comfortable;
    private boolean deliveredOnTime;
    private boolean worthPrice;

    @Column(length = 1000)
    private String comment;

    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getProductId() {
		return productId;
	}

	public void setProductId(Long productId) {
		this.productId = productId;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public int getRating() {
		return rating;
	}

	public void setRating(int rating) {
		this.rating = rating;
	}

	public boolean isQualityGood() {
		return qualityGood;
	}

	public void setQualityGood(boolean qualityGood) {
		this.qualityGood = qualityGood;
	}

	public boolean isDurable() {
		return durable;
	}

	public void setDurable(boolean durable) {
		this.durable = durable;
	}

	public boolean isAttractiveDesign() {
		return attractiveDesign;
	}

	public void setAttractiveDesign(boolean attractiveDesign) {
		this.attractiveDesign = attractiveDesign;
	}

	public boolean isSizeAccurate() {
		return sizeAccurate;
	}

	public void setSizeAccurate(boolean sizeAccurate) {
		this.sizeAccurate = sizeAccurate;
	}

	public boolean isComfortable() {
		return comfortable;
	}

	public void setComfortable(boolean comfortable) {
		this.comfortable = comfortable;
	}

	public boolean isDeliveredOnTime() {
		return deliveredOnTime;
	}

	public void setDeliveredOnTime(boolean deliveredOnTime) {
		this.deliveredOnTime = deliveredOnTime;
	}

	public boolean isWorthPrice() {
		return worthPrice;
	}

	public void setWorthPrice(boolean worthPrice) {
		this.worthPrice = worthPrice;
	}

	public String getComment() {
		return comment;
	}

	public void setComment(String comment) {
		this.comment = comment;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
    
    
    // Getters and Setters
    // (Generate using IDE)
}