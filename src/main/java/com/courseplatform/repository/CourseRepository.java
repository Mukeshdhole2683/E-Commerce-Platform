package com.courseplatform.repository;

import com.courseplatform.entity.Course;
import com.courseplatform.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
    
    List<Course> findByStatus(Course.CourseStatus status);
    
    Page<Course> findByStatus(Course.CourseStatus status, Pageable pageable);
    
    List<Course> findByCategory(Course.CourseCategory category);
    
    Page<Course> findByCategory(Course.CourseCategory category, Pageable pageable);
    
    List<Course> findByInstructor(User instructor);
    
    Page<Course> findByInstructor(User instructor, Pageable pageable);
    
    @Query("SELECT c FROM Course c WHERE c.status = 'PUBLISHED' AND " +
           "(LOWER(c.title) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(c.description) LIKE LOWER(CONCAT('%', :keyword, '%')))")
    Page<Course> searchPublishedCourses(@Param("keyword") String keyword, Pageable pageable);
    
    @Query("SELECT c FROM Course c WHERE c.status = 'PUBLISHED' AND c.category = :category")
    Page<Course> findPublishedCoursesByCategory(@Param("category") Course.CourseCategory category, Pageable pageable);
    
    @Query("SELECT c FROM Course c WHERE c.status = 'PUBLISHED' AND " +
           "c.price BETWEEN :minPrice AND :maxPrice")
    Page<Course> findPublishedCoursesByPriceRange(@Param("minPrice") BigDecimal minPrice, 
                                                  @Param("maxPrice") BigDecimal maxPrice, 
                                                  Pageable pageable);
    
    @Query("SELECT c FROM Course c WHERE c.status = 'PUBLISHED' ORDER BY c.averageRating DESC")
    Page<Course> findTopRatedCourses(Pageable pageable);
    
    @Query("SELECT c FROM Course c WHERE c.status = 'PUBLISHED' ORDER BY SIZE(c.enrollments) DESC")
    Page<Course> findMostPopularCourses(Pageable pageable);
    
    @Query("SELECT c FROM Course c WHERE c.status = 'PUBLISHED' ORDER BY c.createdAt DESC")
    Page<Course> findNewestCourses(Pageable pageable);
    
    @Query("SELECT COUNT(c) FROM Course c WHERE c.instructor = :instructor")
    long countByInstructor(@Param("instructor") User instructor);
    
    @Query("SELECT COUNT(c) FROM Course c WHERE c.status = :status")
    long countByStatus(@Param("status") Course.CourseStatus status);
}