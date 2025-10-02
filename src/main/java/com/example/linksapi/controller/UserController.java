package com.example.linksapi.controller;

import com.example.linksapi.entity.Link;
import com.example.linksapi.entity.User;
import com.example.linksapi.service.LinkService;
import com.example.linksapi.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * REST Controller for User operations and user-specific link profiles
 * Provides endpoints for managing users and accessing their link profiles
 */
@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*") // Allow CORS for web applications
public class UserController {
    
    private final UserService userService;
    private final LinkService linkService;
    
    @Autowired
    public UserController(UserService userService, LinkService linkService) {
        this.userService = userService;
        this.linkService = linkService;
    }
    
    // User Management Endpoints
    
    /**
     * GET /api/users - Get all users
     */
    @GetMapping
    public ResponseEntity<List<User>> getAllUsers(@RequestParam(defaultValue = "false") boolean includeInactive) {
        List<User> users;
        if (includeInactive) {
            users = userService.getAllUsers();
        } else {
            users = userService.getActiveUsers();
        }
        return ResponseEntity.ok(users);
    }
    
    /**
     * GET /api/users/{id} - Get user by ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        Optional<User> user = userService.getUserById(id);
        return user.map(ResponseEntity::ok)
                  .orElse(ResponseEntity.notFound().build());
    }
    
    /**
     * GET /api/users/username/{username} - Get user by username
     */
    @GetMapping("/username/{username}")
    public ResponseEntity<User> getUserByUsername(@PathVariable String username) {
        Optional<User> user = userService.getUserByUsernameIgnoreCase(username);
        return user.map(ResponseEntity::ok)
                  .orElse(ResponseEntity.notFound().build());
    }
    
    /**
     * POST /api/users - Create new user
     */
    @PostMapping
    public ResponseEntity<User> createUser(@Valid @RequestBody User user) {
        try {
            User createdUser = userService.createUser(user);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdUser);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
    }
    
    /**
     * PUT /api/users/{id} - Update user
     */
    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(@PathVariable Long id, @Valid @RequestBody User userDetails) {
        try {
            User updatedUser = userService.updateUser(id, userDetails);
            return ResponseEntity.ok(updatedUser);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * DELETE /api/users/{id} - Soft delete user
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        try {
            userService.deleteUser(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * PUT /api/users/{id}/status - Toggle user active status
     */
    @PutMapping("/{id}/status")
    public ResponseEntity<User> toggleUserStatus(@PathVariable Long id) {
        try {
            User updatedUser = userService.toggleUserStatus(id);
            return ResponseEntity.ok(updatedUser);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    // User Profile and Link Endpoints
    
    /**
     * GET /api/users/{username}/profile - Get user's public profile with all links
     */
    @GetMapping("/{username}/profile")
    public ResponseEntity<List<Link>> getUserProfile(@PathVariable String username) {
        // Check if user exists
        Optional<User> user = userService.getUserByUsernameIgnoreCase(username);
        if (user.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        
        List<Link> links = linkService.getUserLinks(username);
        return ResponseEntity.ok(links);
    }
    
    /**
     * GET /api/users/{username}/links - Get all links for a user
     */
    @GetMapping("/{username}/links")
    public ResponseEntity<List<Link>> getUserLinks(@PathVariable String username) {
        // Check if user exists
        Optional<User> user = userService.getUserByUsernameIgnoreCase(username);
        if (user.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        
        List<Link> links = linkService.getUserLinks(username);
        return ResponseEntity.ok(links);
    }
    
    /**
     * GET /api/users/{username}/links/featured - Get featured links for a user
     */
    @GetMapping("/{username}/links/featured")
    public ResponseEntity<List<Link>> getUserFeaturedLinks(@PathVariable String username) {
        // Check if user exists
        Optional<User> user = userService.getUserByUsernameIgnoreCase(username);
        if (user.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        
        List<Link> links = linkService.getUserFeaturedLinks(username);
        return ResponseEntity.ok(links);
    }
    
    /**
     * GET /api/users/{username}/links/platform/{platform} - Get links by platform for a user
     */
    @GetMapping("/{username}/links/platform/{platform}")
    public ResponseEntity<List<Link>> getUserLinksByPlatform(@PathVariable String username, @PathVariable String platform) {
        // Check if user exists
        Optional<User> user = userService.getUserByUsernameIgnoreCase(username);
        if (user.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        
        List<Link> links = linkService.getUserLinksByPlatform(username, platform.toUpperCase());
        return ResponseEntity.ok(links);
    }
    
    /**
     * GET /api/users/{username}/links/count - Get count of active links for a user
     */
    @GetMapping("/{username}/links/count")
    public ResponseEntity<Long> getUserLinksCount(@PathVariable String username) {
        // Check if user exists
        Optional<User> user = userService.getUserByUsernameIgnoreCase(username);
        if (user.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        
        long count = linkService.getUserLinksCount(username);
        return ResponseEntity.ok(count);
    }
    
    // Search and Discovery Endpoints
    
    /**
     * GET /api/users/search?q={query} - Search users by display name
     */
    @GetMapping("/search")
    public ResponseEntity<List<User>> searchUsers(@RequestParam("q") String query) {
        List<User> users = userService.searchUsersByDisplayName(query);
        return ResponseEntity.ok(users);
    }
    
    /**
     * GET /api/users/featured - Get users with featured links
     */
    @GetMapping("/featured")
    public ResponseEntity<List<User>> getUsersWithFeaturedLinks() {
        List<User> users = userService.getUsersWithFeaturedLinks();
        return ResponseEntity.ok(users);
    }
    
    /**
     * GET /api/users/popular - Get users ordered by link count
     */
    @GetMapping("/popular")
    public ResponseEntity<List<User>> getPopularUsers() {
        List<User> users = userService.getUsersOrderedByLinkCount();
        return ResponseEntity.ok(users);
    }
    
    /**
     * GET /api/users/count - Get count of active users
     */
    @GetMapping("/count")
    public ResponseEntity<Long> getActiveUsersCount() {
        long count = userService.getActiveUsersCount();
        return ResponseEntity.ok(count);
    }
    
    // Profile Management Endpoints
    
    /**
     * PUT /api/users/{id}/bio - Update user bio
     */
    @PutMapping("/{id}/bio")
    public ResponseEntity<User> updateUserBio(@PathVariable Long id, @RequestBody String bio) {
        try {
            User updatedUser = userService.updateBio(id, bio);
            return ResponseEntity.ok(updatedUser);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * PUT /api/users/{id}/profile-image - Update user profile image
     */
    @PutMapping("/{id}/profile-image")
    public ResponseEntity<User> updateUserProfileImage(@PathVariable Long id, @RequestBody String profileImageUrl) {
        try {
            User updatedUser = userService.updateProfileImage(id, profileImageUrl);
            return ResponseEntity.ok(updatedUser);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * GET /api/users/check-username/{username} - Check if username is available
     */
    @GetMapping("/check-username/{username}")
    public ResponseEntity<Boolean> checkUsernameAvailable(@PathVariable String username) {
        boolean exists = userService.usernameExists(username);
        return ResponseEntity.ok(!exists); // Return true if username is available (not exists)
    }
}