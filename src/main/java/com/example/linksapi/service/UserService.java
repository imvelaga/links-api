package com.example.linksapi.service;

import com.example.linksapi.dto.SignupRequest;
import com.example.linksapi.entity.User;
import com.example.linksapi.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.Optional;

/**
 * Service class for User entity operations
 * Handles business logic for user profile management
 */
@Service
public class UserService {
    
    private final UserRepository userRepository;
    
    @Autowired
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    
    /**
     * Get all users
     */
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
    
    /**
     * Get all active users
     */
    public List<User> getActiveUsers() {
        return userRepository.findByIsActiveTrue();
    }
    
    /**
     * Get user by ID
     */
    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }
    
    /**
     * Get user by username
     */
    public Optional<User> getUserByUsername(String username) {
        return userRepository.findByUsername(username);
    }
    
    /**
     * Get user by username (case insensitive)
     */
    public Optional<User> getUserByUsernameIgnoreCase(String username) {
        return userRepository.findByUsernameIgnoreCase(username);
    }
    
    /**
     * Create new user
     */
    public User createUser(User user) {
        // Check if username already exists
        if (userRepository.existsByUsernameIgnoreCase(user.getUsername())) {
            throw new RuntimeException("Username already exists: " + user.getUsername());
        }
        
        return userRepository.save(user);
    }
    
    /**
     * Update user
     */
    public User updateUser(Long id, User userDetails) {
        Optional<User> userOpt = userRepository.findById(id);
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            
            // Check if username change conflicts with existing user
            if (!user.getUsername().equals(userDetails.getUsername()) && 
                userRepository.existsByUsernameIgnoreCase(userDetails.getUsername())) {
                throw new RuntimeException("Username already exists: " + userDetails.getUsername());
            }
            
            user.setUsername(userDetails.getUsername());
            user.setDisplayName(userDetails.getDisplayName());
            user.setBio(userDetails.getBio());
            user.setProfileImage(userDetails.getProfileImage());
            user.setIsActive(userDetails.getIsActive());
            
            return userRepository.save(user);
        } else {
            throw new RuntimeException("User not found with id: " + id);
        }
    }
    
    /**
     * Soft delete user (set active to false)
     */
    public void deleteUser(Long id) {
        Optional<User> userOpt = userRepository.findById(id);
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            user.setIsActive(false);
            userRepository.save(user);
        } else {
            throw new RuntimeException("User not found with id: " + id);
        }
    }
    
    /**
     * Hard delete user
     */
    public void hardDeleteUser(Long id) {
        if (userRepository.existsById(id)) {
            userRepository.deleteById(id);
        } else {
            throw new RuntimeException("User not found with id: " + id);
        }
    }
    
    /**
     * Check if username exists
     */
    public boolean usernameExists(String username) {
        return userRepository.existsByUsernameIgnoreCase(username);
    }
    
    /**
     * Search users by display name
     */
    public List<User> searchUsersByDisplayName(String displayName) {
        return userRepository.findByDisplayNameContainingIgnoreCaseAndIsActiveTrue(displayName);
    }
    
    /**
     * Search users by bio content
     */
    public List<User> searchUsersByBio(String keyword) {
        return userRepository.findByBioContaining(keyword);
    }
    
    /**
     * Get users with featured links
     */
    public List<User> getUsersWithFeaturedLinks() {
        return userRepository.findUsersWithFeaturedLinks();
    }
    
    /**
     * Get users ordered by number of links
     */
    public List<User> getUsersOrderedByLinkCount() {
        return userRepository.findUsersOrderByLinkCount();
    }
    
    /**
     * Get count of active users
     */
    public long getActiveUsersCount() {
        return userRepository.countByIsActiveTrue();
    }
    
    /**
     * Toggle user active status
     */
    public User toggleUserStatus(Long id) {
        Optional<User> userOpt = userRepository.findById(id);
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            user.setIsActive(!user.getIsActive());
            return userRepository.save(user);
        } else {
            throw new RuntimeException("User not found with id: " + id);
        }
    }
    
    /**
     * Update user profile image
     */
    public User updateProfileImage(Long id, String profileImageUrl) {
        Optional<User> userOpt = userRepository.findById(id);
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            user.setProfileImage(profileImageUrl);
            return userRepository.save(user);
        } else {
            throw new RuntimeException("User not found with id: " + id);
        }
    }
    
    /**
     * Update user bio
     */
    public User updateBio(Long id, String bio) {
        Optional<User> userOpt = userRepository.findById(id);
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            user.setBio(bio);
            return userRepository.save(user);
        } else {
            throw new RuntimeException("User not found with id: " + id);
        }
    }
    
    // Authentication Methods
    
    /**
     * Register a new user with email and password
     */
    public User registerUser(SignupRequest signupRequest) {
        // Check if username already exists
        if (userRepository.existsByUsernameIgnoreCase(signupRequest.getUsername())) {
            throw new RuntimeException("Username already exists: " + signupRequest.getUsername());
        }
        
        // Check if email already exists
        if (userRepository.findByEmail(signupRequest.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists: " + signupRequest.getEmail());
        }
        
        // Create new user
        User user = new User();
        user.setUsername(signupRequest.getUsername());
        user.setEmail(signupRequest.getEmail());
        user.setPassword(hashPassword(signupRequest.getPassword())); // Hash the password
        user.setDisplayName(signupRequest.getDisplayName());
        user.setBio(signupRequest.getBio());
        user.setIsActive(true);
        
        return userRepository.save(user);
    }
    
    /**
     * Authenticate user with email and password
     */
    public Optional<User> authenticateUser(String email, String password) {
        Optional<User> userOpt = userRepository.findByEmail(email);
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            if (user.getIsActive() && verifyPassword(password, user.getPassword())) {
                return Optional.of(user);
            }
        }
        return Optional.empty();
    }
    
    /**
     * Get user by email
     */
    public Optional<User> getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }
    
    /**
     * Check if email exists
     */
    public boolean emailExists(String email) {
        return userRepository.findByEmail(email).isPresent();
    }
    
    // Password Utility Methods
    
    /**
     * Hash password using SHA-256 (simple implementation)
     * Note: In production, use BCrypt or similar strong hashing
     */
    private String hashPassword(String password) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hashBytes = digest.digest(password.getBytes());
            StringBuilder hexString = new StringBuilder();
            
            for (byte b : hashBytes) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) {
                    hexString.append('0');
                }
                hexString.append(hex);
            }
            
            return hexString.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Error hashing password", e);
        }
    }
    
    /**
     * Verify password against hash
     */
    private boolean verifyPassword(String password, String hashedPassword) {
        return hashPassword(password).equals(hashedPassword);
    }
}