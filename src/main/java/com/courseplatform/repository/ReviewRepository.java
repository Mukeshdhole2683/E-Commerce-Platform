package com.courseplatform.repository;

import com.courseplatform.entity.Course;
import com.courseplatform.entity.Review;
import com.courseplatform.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {
    
    Optional<Review> findByUserAndCourse(User user, Course course);
    
    boolean existsByUserAndCourse(User user, Course course);
    
    List<Review> findByCourse(Course course);
    
    Page<Review> findByCourse(Course course, Pageable pageable);
    
    List<Review> findByUser(User user);
    
    @Query("SELECT AVG(r.rating) FROM Review r WHERE r.course = :course")
    Double getAverageRatingByCourse(@Param("course") Course course);
    
    @Query("SELECT COUNT(r) FROM Review r WHERE r.course = :course")
    long countByCourse(@Param("course") Course course);
    
    @Query("SELECT r FROM Review r WHERE r.course = :course ORDER BY r.createdAt DESC")
    Page<Review> findByCourseOrderByCreatedAtDesc(@Param("course") Course course, Pageable pageable);
    
    @Query("SELECT r FROM Review r WHERE r.course = :course AND r.rating = :rating")
    List<Review> findByCourseAndRating(@Param("course") Course course, @Param("rating") Integer rating);
}