package com.courseplatform.controller;

import com.courseplatform.dto.CourseDto;
import com.courseplatform.entity.Course;
import com.courseplatform.entity.User;
import com.courseplatform.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/courses")
@CrossOrigin(origins = "*")
public class CourseController {
    
    @Autowired
    private CourseService courseService;
    
    // Public endpoints for browsing courses
    @GetMapping("/public")
    public ResponseEntity<Page<CourseDto>> getPublishedCourses(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "12") int size,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "desc") String sortDir) {
        
        Sort sort = sortDir.equalsIgnoreCase("desc") ? 
            Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);
        
        Page<Course> courses = courseService.findPublishedCourses(pageable);
        Page<CourseDto> courseDtos = courses.map(courseService::convertToDto);
        
        return ResponseEntity.ok(courseDtos);
    }
    
    @GetMapping("/public/{id}")
    public ResponseEntity<?> getCourseById(@PathVariable Long id) {
        return courseService.findById(id)
            .map(course -> {
                if (course.getStatus() != Course.CourseStatus.PUBLISHED) {
                    Map<String, String> error = new HashMap<>();
                    error.put("error", "Course not available");
                    return ResponseEntity.badRequest().body(error);
                }
                return ResponseEntity.ok(courseService.convertToDto(course));
            })
            .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/public/search")
    public ResponseEntity<Page<CourseDto>> searchCourses(
            @RequestParam String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "12") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        Page<Course> courses = courseService.searchCourses(keyword, pageable);
        Page<CourseDto> courseDtos = courses.map(courseService::convertToDto);
        
        return ResponseEntity.ok(courseDtos);
    }
    
    @GetMapping("/public/category/{category}")
    public ResponseEntity<Page<CourseDto>> getCoursesByCategory(
            @PathVariable Course.CourseCategory category,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "12") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        Page<Course> courses = courseService.findCoursesByCategory(category, pageable);
        Page<CourseDto> courseDtos = courses.map(courseService::convertToDto);
        
        return ResponseEntity.ok(courseDtos);
    }
    
    @GetMapping("/public/top-rated")
    public ResponseEntity<Page<CourseDto>> getTopRatedCourses(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "12") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        Page<Course> courses = courseService.findTopRatedCourses(pageable);
        Page<CourseDto> courseDtos = courses.map(courseService::convertToDto);
        
        return ResponseEntity.ok(courseDtos);
    }
    
    @GetMapping("/public/popular")
    public ResponseEntity<Page<CourseDto>> getMostPopularCourses(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "12") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        Page<Course> courses = courseService.findMostPopularCourses(pageable);
        Page<CourseDto> courseDtos = courses.map(courseService::convertToDto);
        
        return ResponseEntity.ok(courseDtos);
    }
    
    @GetMapping("/public/newest")
    public ResponseEntity<Page<CourseDto>> getNewestCourses(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "12") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        Page<Course> courses = courseService.findNewestCourses(pageable);
        Page<CourseDto> courseDtos = courses.map(courseService::convertToDto);
        
        return ResponseEntity.ok(courseDtos);
    }
    
    @GetMapping("/public/price-range")
    public ResponseEntity<Page<CourseDto>> getCoursesByPriceRange(
            @RequestParam BigDecimal minPrice,
            @RequestParam BigDecimal maxPrice,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "12") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        Page<Course> courses = courseService.findCoursesByPriceRange(minPrice, maxPrice, pageable);
        Page<CourseDto> courseDtos = courses.map(courseService::convertToDto);
        
        return ResponseEntity.ok(courseDtos);
    }
    
    // Protected endpoint to check enrollment status
    @GetMapping("/{id}/enrollment-status")
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<?> getEnrollmentStatus(@PathVariable Long id, Authentication authentication) {
        User student = (User) authentication.getPrincipal();
        boolean isEnrolled = courseService.isStudentEnrolled(id, student);
        
        Map<String, Boolean> response = new HashMap<>();
        response.put("enrolled", isEnrolled);
        
        return ResponseEntity.ok(response);
    }
}