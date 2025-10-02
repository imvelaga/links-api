package com.example.linksapi.controller;

import com.example.linksapi.entity.Link;
import com.example.linksapi.service.LinkService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * REST Controller for Link operations
 * Provides CRUD endpoints for managing links
 */
@RestController
@RequestMapping("/api/links")
@CrossOrigin(origins = "*") // Allow CORS for web applications
public class LinkController {
    
    private final LinkService linkService;
    
    @Autowired
    public LinkController(LinkService linkService) {
        this.linkService = linkService;
    }
    
    /**
     * GET /api/links - Get all links
     */
    @GetMapping
    public ResponseEntity<List<Link>> getAllLinks(@RequestParam(defaultValue = "false") boolean includeInactive) {
        List<Link> links;
        if (includeInactive) {
            links = linkService.getAllLinks();
        } else {
            links = linkService.getActiveLinks();
        }
        return ResponseEntity.ok(links);
    }
    
    /**
     * GET /api/links/{id} - Get link by ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<Link> getLinkById(@PathVariable Long id) {
        Optional<Link> link = linkService.getLinkById(id);
        return link.map(ResponseEntity::ok)
                  .orElse(ResponseEntity.notFound().build());
    }
    
    /**
     * POST /api/links - Create a new link
     */
    @PostMapping
    public ResponseEntity<Link> createLink(@Valid @RequestBody Link link) {
        try {
            Link createdLink = linkService.createLink(link);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdLink);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    /**
     * PUT /api/links/{id} - Update an existing link
     */
    @PutMapping("/{id}")
    public ResponseEntity<Link> updateLink(@PathVariable Long id, @Valid @RequestBody Link linkDetails) {
        try {
            Link updatedLink = linkService.updateLink(id, linkDetails);
            return ResponseEntity.ok(updatedLink);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * DELETE /api/links/{id} - Soft delete a link
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLink(@PathVariable Long id) {
        try {
            linkService.deleteLink(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * DELETE /api/links/{id}/permanent - Permanently delete a link
     */
    @DeleteMapping("/{id}/permanent")
    public ResponseEntity<Void> permanentlyDeleteLink(@PathVariable Long id) {
        try {
            linkService.permanentlyDeleteLink(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * GET /api/links/search/title - Search links by title
     */
    @GetMapping("/search/title")
    public ResponseEntity<List<Link>> searchLinksByTitle(@RequestParam String query) {
        List<Link> links = linkService.searchLinksByTitle(query);
        return ResponseEntity.ok(links);
    }
    
    /**
     * GET /api/links/search/description - Search links by description
     */
    @GetMapping("/search/description")
    public ResponseEntity<List<Link>> searchLinksByDescription(@RequestParam String query) {
        List<Link> links = linkService.searchLinksByDescription(query);
        return ResponseEntity.ok(links);
    }
    
    /**
     * GET /api/links/count - Get count of active links
     */
    @GetMapping("/count")
    public ResponseEntity<Long> getActiveLinksCount() {
        long count = linkService.getActiveLinksCount();
        return ResponseEntity.ok(count);
    }
    
    // Social Media Link Hub Endpoints
    
    /**
     * GET /api/links/profile - Get all links for public profile (ordered)
     */
    @GetMapping("/profile")
    public ResponseEntity<List<Link>> getProfileLinks() {
        List<Link> links = linkService.getLinksForPublicProfile();
        return ResponseEntity.ok(links);
    }
    
    /**
     * GET /api/links/featured - Get featured links only
     */
    @GetMapping("/featured")
    public ResponseEntity<List<Link>> getFeaturedLinks() {
        List<Link> links = linkService.getFeaturedLinks();
        return ResponseEntity.ok(links);
    }
    
    /**
     * GET /api/links/platform/{platform} - Get links by platform
     */
    @GetMapping("/platform/{platform}")
    public ResponseEntity<List<Link>> getLinksByPlatform(@PathVariable String platform) {
        List<Link> links = linkService.getLinksByPlatform(platform);
        return ResponseEntity.ok(links);
    }
    
    /**
     * POST /api/links/{id}/click - Track link click (increment counter)
     */
    @PostMapping("/{id}/click")
    public ResponseEntity<Void> trackClick(@PathVariable Long id) {
        try {
            linkService.incrementClickCount(id);
            return ResponseEntity.ok().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * PUT /api/links/{id}/featured - Toggle featured status
     */
    @PutMapping("/{id}/featured")
    public ResponseEntity<Link> toggleFeatured(@PathVariable Long id) {
        try {
            Link updatedLink = linkService.toggleFeatured(id);
            return ResponseEntity.ok(updatedLink);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * PUT /api/links/reorder - Reorder links by display order
     */
    @PutMapping("/reorder")
    public ResponseEntity<Void> reorderLinks(@RequestBody List<Long> linkIds) {
        try {
            linkService.reorderLinks(linkIds);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
}
