package com.example.linksapi.service;

import com.example.linksapi.entity.Link;
import com.example.linksapi.repository.LinkRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Service class for Link operations
 * Contains business logic for managing links
 */
@Service
public class LinkService {
    
    private final LinkRepository linkRepository;
    
    @Autowired
    public LinkService(LinkRepository linkRepository) {
        this.linkRepository = linkRepository;
    }
    
    /**
     * Get all links
     */
    public List<Link> getAllLinks() {
        return linkRepository.findAll();
    }
    
    /**
     * Get all active links
     */
    public List<Link> getActiveLinks() {
        return linkRepository.findByIsActiveTrue();
    }
    
    /**
     * Get link by ID
     */
    public Optional<Link> getLinkById(Long id) {
        return linkRepository.findById(id);
    }
    
    /**
     * Create a new link
     */
    public Link createLink(Link link) {
        // Check if URL already exists
        Optional<Link> existingLink = linkRepository.findByUrl(link.getUrl());
        if (existingLink.isPresent()) {
            throw new RuntimeException("Link with this URL already exists");
        }
        return linkRepository.save(link);
    }
    
    /**
     * Update an existing link
     */
    public Link updateLink(Long id, Link linkDetails) {
        Optional<Link> optionalLink = linkRepository.findById(id);
        if (optionalLink.isPresent()) {
            Link link = optionalLink.get();
            link.setTitle(linkDetails.getTitle());
            link.setUrl(linkDetails.getUrl());
            link.setDescription(linkDetails.getDescription());
            link.setIsActive(linkDetails.getIsActive());
            return linkRepository.save(link);
        } else {
            throw new RuntimeException("Link not found with id: " + id);
        }
    }
    
    /**
     * Delete a link (soft delete by setting isActive to false)
     */
    public void deleteLink(Long id) {
        Optional<Link> optionalLink = linkRepository.findById(id);
        if (optionalLink.isPresent()) {
            Link link = optionalLink.get();
            link.setIsActive(false);
            linkRepository.save(link);
        } else {
            throw new RuntimeException("Link not found with id: " + id);
        }
    }
    
    /**
     * Permanently delete a link
     */
    public void permanentlyDeleteLink(Long id) {
        if (linkRepository.existsById(id)) {
            linkRepository.deleteById(id);
        } else {
            throw new RuntimeException("Link not found with id: " + id);
        }
    }
    
    /**
     * Search links by title
     */
    public List<Link> searchLinksByTitle(String title) {
        return linkRepository.findByTitleContainingIgnoreCaseAndIsActiveTrue(title);
    }
    
    /**
     * Search links by description
     */
    public List<Link> searchLinksByDescription(String keyword) {
        return linkRepository.findByDescriptionContaining(keyword);
    }
    
    /**
     * Get count of active links
     */
    public long getActiveLinksCount() {
        return linkRepository.countByIsActiveTrue();
    }
    
    /**
     * Get links ordered by display order for public profile
     */
    public List<Link> getLinksForPublicProfile() {
        return linkRepository.findByIsActiveTrueOrderByDisplayOrderAsc();
    }
    
    /**
     * Get featured links only
     */
    public List<Link> getFeaturedLinks() {
        return linkRepository.findByIsActiveTrueAndIsFeaturedTrueOrderByDisplayOrderAsc();
    }
    
    /**
     * Get links by platform
     */
    public List<Link> getLinksByPlatform(String platform) {
        return linkRepository.findByPlatformAndIsActiveTrueOrderByDisplayOrderAsc(platform);
    }
    
    /**
     * Increment click count for a link
     */
    public void incrementClickCount(Long id) {
        Optional<Link> linkOpt = linkRepository.findById(id);
        if (linkOpt.isPresent()) {
            Link link = linkOpt.get();
            link.incrementClickCount();
            linkRepository.save(link);
        } else {
            throw new RuntimeException("Link not found with id: " + id);
        }
    }
    
    /**
     * Reorder links - update display order
     */
    public void reorderLinks(List<Long> linkIds) {
        for (int i = 0; i < linkIds.size(); i++) {
            Long linkId = linkIds.get(i);
            Optional<Link> linkOpt = linkRepository.findById(linkId);
            if (linkOpt.isPresent()) {
                Link link = linkOpt.get();
                link.setDisplayOrder(i);
                linkRepository.save(link);
            }
        }
    }
    
    /**
     * Toggle featured status
     */
    public Link toggleFeatured(Long id) {
        Optional<Link> linkOpt = linkRepository.findById(id);
        if (linkOpt.isPresent()) {
            Link link = linkOpt.get();
            link.setIsFeatured(!link.getIsFeatured());
            return linkRepository.save(link);
        } else {
            throw new RuntimeException("Link not found with id: " + id);
        }
    }
    
    // User-specific methods
    
    /**
     * Get all links for a specific user (ordered for public profile)
     */
    public List<Link> getUserLinks(String username) {
        return linkRepository.findByUserUsernameAndIsActiveTrueOrderByDisplayOrderAsc(username);
    }
    
    /**
     * Get all links for a user by user ID
     */
    public List<Link> getUserLinksById(Long userId) {
        return linkRepository.findByUserIdAndIsActiveTrueOrderByDisplayOrderAsc(userId);
    }
    
    /**
     * Get featured links for a specific user
     */
    public List<Link> getUserFeaturedLinks(String username) {
        return linkRepository.findByUserUsernameAndIsActiveTrueAndIsFeaturedTrueOrderByDisplayOrderAsc(username);
    }
    
    /**
     * Get links by platform for a specific user
     */
    public List<Link> getUserLinksByPlatform(String username, String platform) {
        return linkRepository.findByUserUsernameAndPlatformAndIsActiveTrueOrderByDisplayOrderAsc(username, platform);
    }
    
    /**
     * Get count of active links for a user
     */
    public long getUserLinksCount(String username) {
        return linkRepository.countByUserUsernameAndIsActiveTrue(username);
    }
    
    /**
     * Get count of active links for a user by ID
     */
    public long getUserLinksCountById(Long userId) {
        return linkRepository.countByUserIdAndIsActiveTrue(userId);
    }
}
