package com.example.linksapi.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Min;
import java.time.LocalDateTime;

/**
 * Personal Link entity representing social media and personal links
 * Designed for creating a personal link hub (like Linktree)
 */
@Entity
@Table(name = "links")
public class Link {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    @NotBlank(message = "Title is required")
    private String title;
    
    @Column(nullable = false, length = 2048)
    @NotBlank(message = "URL is required")
    @Pattern(regexp = "^(https?|ftp)://[^\\s/$.?#].[^\\s]*$", message = "URL must be valid")
    private String url;
    
    @Column(length = 1000)
    private String description;
    
    // Social media platform (e.g., "facebook", "instagram", "linkedin", "custom")
    @Column(name = "platform", length = 50)
    private String platform;
    
    // Icon name or CSS class (e.g., "fab fa-facebook", "instagram-icon")
    @Column(name = "icon", length = 100)
    private String icon;
    
    // Display order for UI (lower numbers appear first)
    @Column(name = "display_order")
    @Min(value = 0, message = "Display order must be non-negative")
    private Integer displayOrder = 0;
    
    // Color theme for the link button (hex color)
    @Column(name = "color", length = 7)
    @Pattern(regexp = "^#([A-Fa-f0-9]{6}|[A-Fa-f0-9]{3})$", message = "Color must be a valid hex color")
    private String color;
    
    // Whether this link should be featured/highlighted
    @Column(name = "is_featured")
    private Boolean isFeatured = false;
    
    // Click count for analytics
    @Column(name = "click_count")
    private Long clickCount = 0L;
    
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    @Column(name = "is_active")
    private Boolean isActive = true;
    
    // User relationship - many links belong to one user
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    @JsonBackReference
    private User user;
    
    // Default constructor
    public Link() {
    }
    
    // Constructor with required fields
    public Link(String title, String url) {
        this.title = title;
        this.url = url;
    }
    
    // Constructor with social media fields
    public Link(String title, String url, String description, String platform, String icon) {
        this.title = title;
        this.url = url;
        this.description = description;
        this.platform = platform;
        this.icon = icon;
    }
    
    // JPA lifecycle methods
    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }
    
    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public String getUrl() {
        return url;
    }
    
    public void setUrl(String url) {
        this.url = url;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    
    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
    
    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
    
    public Boolean getIsActive() {
        return isActive;
    }
    
    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }
    
    public String getPlatform() {
        return platform;
    }
    
    public void setPlatform(String platform) {
        this.platform = platform;
    }
    
    public String getIcon() {
        return icon;
    }
    
    public void setIcon(String icon) {
        this.icon = icon;
    }
    
    public Integer getDisplayOrder() {
        return displayOrder;
    }
    
    public void setDisplayOrder(Integer displayOrder) {
        this.displayOrder = displayOrder;
    }
    
    public String getColor() {
        return color;
    }
    
    public void setColor(String color) {
        this.color = color;
    }
    
    public Boolean getIsFeatured() {
        return isFeatured;
    }
    
    public void setIsFeatured(Boolean isFeatured) {
        this.isFeatured = isFeatured;
    }
    
    public Long getClickCount() {
        return clickCount;
    }
    
    public void setClickCount(Long clickCount) {
        this.clickCount = clickCount;
    }
    
    // Method to increment click count
    public void incrementClickCount() {
        this.clickCount = (this.clickCount == null) ? 1L : this.clickCount + 1L;
    }
    
    public User getUser() {
        return user;
    }
    
    public void setUser(User user) {
        this.user = user;
    }
    
    @Override
    public String toString() {
        return "Link{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", url='" + url + '\'' +
                ", description='" + description + '\'' +
                ", platform='" + platform + '\'' +
                ", icon='" + icon + '\'' +
                ", displayOrder=" + displayOrder +
                ", color='" + color + '\'' +
                ", isFeatured=" + isFeatured +
                ", clickCount=" + clickCount +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                ", isActive=" + isActive +
                ", userId=" + (user != null ? user.getId() : null) +
                '}';
    }
}
