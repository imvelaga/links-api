package com.example.linksapi.model;

/**
 * Enum representing popular social media and personal link platforms
 * Each platform includes default styling information
 */
public enum SocialPlatform {
    
    // Social Media Platforms
    FACEBOOK("Facebook", "fab fa-facebook-f", "#1877F2"),
    INSTAGRAM("Instagram", "fab fa-instagram", "#E4405F"),
    TWITTER("Twitter/X", "fab fa-x-twitter", "#1DA1F2"),
    LINKEDIN("LinkedIn", "fab fa-linkedin-in", "#0077B5"),
    YOUTUBE("YouTube", "fab fa-youtube", "#FF0000"),
    TIKTOK("TikTok", "fab fa-tiktok", "#000000"),
    SNAPCHAT("Snapchat", "fab fa-snapchat-ghost", "#FFFC00"),
    PINTEREST("Pinterest", "fab fa-pinterest-p", "#BD081C"),
    DISCORD("Discord", "fab fa-discord", "#5865F2"),
    TELEGRAM("Telegram", "fab fa-telegram-plane", "#26A5E4"),
    WHATSAPP("WhatsApp", "fab fa-whatsapp", "#25D366"),
    
    // Professional Platforms
    GITHUB("GitHub", "fab fa-github", "#181717"),
    STACKOVERFLOW("Stack Overflow", "fab fa-stack-overflow", "#F58025"),
    BEHANCE("Behance", "fab fa-behance", "#1769FF"),
    DRIBBBLE("Dribbble", "fab fa-dribbble", "#EA4C89"),
    
    // Content Platforms
    MEDIUM("Medium", "fab fa-medium-m", "#000000"),
    SUBSTACK("Substack", "fas fa-newspaper", "#FF6719"),
    TWITCH("Twitch", "fab fa-twitch", "#9146FF"),
    SPOTIFY("Spotify", "fab fa-spotify", "#1ED760"),
    
    // Business & E-commerce
    WEBSITE("Website", "fas fa-globe", "#007BFF"),
    BLOG("Blog", "fas fa-blog", "#6C757D"),
    PORTFOLIO("Portfolio", "fas fa-briefcase", "#28A745"),
    EMAIL("Email", "fas fa-envelope", "#DC3545"),
    PHONE("Phone", "fas fa-phone", "#17A2B8"),
    
    // Custom
    CUSTOM("Custom Link", "fas fa-link", "#6F42C1");
    
    private final String displayName;
    private final String iconClass;
    private final String defaultColor;
    
    SocialPlatform(String displayName, String iconClass, String defaultColor) {
        this.displayName = displayName;
        this.iconClass = iconClass;
        this.defaultColor = defaultColor;
    }
    
    public String getDisplayName() {
        return displayName;
    }
    
    public String getIconClass() {
        return iconClass;
    }
    
    public String getDefaultColor() {
        return defaultColor;
    }
    
    /**
     * Get platform by name (case-insensitive)
     */
    public static SocialPlatform fromString(String platformName) {
        if (platformName == null) {
            return CUSTOM;
        }
        
        try {
            return SocialPlatform.valueOf(platformName.toUpperCase());
        } catch (IllegalArgumentException e) {
            return CUSTOM;
        }
    }
    
    /**
     * Check if a platform is social media
     */
    public boolean isSocialMedia() {
        return this == FACEBOOK || this == INSTAGRAM || this == TWITTER || 
               this == LINKEDIN || this == YOUTUBE || this == TIKTOK || 
               this == SNAPCHAT || this == PINTEREST || this == DISCORD || 
               this == TELEGRAM || this == WHATSAPP;
    }
    
    /**
     * Check if a platform is professional
     */
    public boolean isProfessional() {
        return this == LINKEDIN || this == GITHUB || this == STACKOVERFLOW || 
               this == BEHANCE || this == DRIBBBLE || this == PORTFOLIO;
    }
}