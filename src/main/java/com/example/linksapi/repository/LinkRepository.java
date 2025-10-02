package com.example.linksapi.repository;

import com.example.linksapi.entity.Link;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Link entity
 * Extends JpaRepository to provide CRUD operations
 */
@Repository
public interface LinkRepository extends JpaRepository<Link, Long> {
    
    // Find all active links
    List<Link> findByIsActiveTrue();
    
    // Find links by title (case insensitive)
    List<Link> findByTitleContainingIgnoreCase(String title);
    
    // Find link by URL
    Optional<Link> findByUrl(String url);
    
    // Find active links by title containing keyword
    List<Link> findByTitleContainingIgnoreCaseAndIsActiveTrue(String title);
    
    // Custom query to find links by description containing keyword
    @Query("SELECT l FROM Link l WHERE LOWER(l.description) LIKE LOWER(CONCAT('%', :keyword, '%')) AND l.isActive = true")
    List<Link> findByDescriptionContaining(@Param("keyword") String keyword);
    
    // Count active links
    long countByIsActiveTrue();
    
    // Find active links ordered by display order
    List<Link> findByIsActiveTrueOrderByDisplayOrderAsc();
    
    // Find featured active links ordered by display order
    List<Link> findByIsActiveTrueAndIsFeaturedTrueOrderByDisplayOrderAsc();
    
    // Find active links by platform ordered by display order
    List<Link> findByPlatformAndIsActiveTrueOrderByDisplayOrderAsc(String platform);
}
