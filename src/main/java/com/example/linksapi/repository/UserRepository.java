package com.example.linksapi.repository;

import com.example.linksapi.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository interface for User entity
 * Provides data access operations for user profiles
 */
@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    
    // Find user by username (unique identifier)
    Optional<User> findByUsername(String username);
    
    // Find user by username (case insensitive)
    Optional<User> findByUsernameIgnoreCase(String username);
    
    // Check if username exists
    boolean existsByUsername(String username);
    
    // Check if username exists (case insensitive)
    boolean existsByUsernameIgnoreCase(String username);
    
    // Find user by email (unique identifier)
    Optional<User> findByEmail(String email);
    
    // Check if email exists
    boolean existsByEmail(String email);
    
    // Find active users only
    List<User> findByIsActiveTrue();
    
    // Find users by display name containing keyword (case insensitive)
    List<User> findByDisplayNameContainingIgnoreCase(String displayName);
    
    // Find active users by display name containing keyword
    List<User> findByDisplayNameContainingIgnoreCaseAndIsActiveTrue(String displayName);
    
    // Find users with bio containing keyword
    @Query("SELECT u FROM User u WHERE LOWER(u.bio) LIKE LOWER(CONCAT('%', :keyword, '%')) AND u.isActive = true")
    List<User> findByBioContaining(@Param("keyword") String keyword);
    
    // Count active users
    long countByIsActiveTrue();
    
    // Find users with the most links
    @Query("SELECT u FROM User u JOIN u.links l WHERE l.isActive = true GROUP BY u.id ORDER BY COUNT(l) DESC")
    List<User> findUsersOrderByLinkCount();
    
    // Find users with featured links
    @Query("SELECT DISTINCT u FROM User u JOIN u.links l WHERE l.isActive = true AND l.isFeatured = true")
    List<User> findUsersWithFeaturedLinks();
}