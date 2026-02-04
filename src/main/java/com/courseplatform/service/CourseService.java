package com.courseplatform.service;

import com.courseplatform.dto.CourseDto;
import com.courseplatform.entity.Course;
import com.courseplatform.entity.User;
import com.courseplatform.repository.CourseRepository;
import com.courseplatform.repository.EnrollmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class CourseService {
    
    @Autowired
    private CourseRepository courseRepository;
    
    @Autowired
    private EnrollmentRepository enrollmentRepository;
    
    public Course createCourse(CourseDto courseDto, User instructor) {
        Course course = new Course();
        course.setTitle(courseDto.getTitle());
        course.setDescription(courseDto.getDescription());
        course.setPrice(courseDto.getPrice());
        course.setDiscountPrice(courseDto.getDiscountPrice());
        course.setThumbnailUrl(courseDto.getThumbnailUrl());
        course.setCategory(courseDto.getCategory());
        course.setDurationInHours(courseDto.getDurationInHours());
        course.setInstructor(instructor);
        course.setStatus(Course.CourseStatus.DRAFT);
        
        return courseRepository.save(course);
    }
    
    public Course updateCourse(Long courseId, CourseDto courseDto, User instructor) {
        Course course = courseRepository.findById(courseId)
            .orElseThrow(() -> new RuntimeException("Course not found"));
        
        if (!course.getInstructor().getId().equals(instructor.getId())) {
            throw new RuntimeException("You can only update your own courses");
        }
        
        course.setTitle(courseDto.getTitle());
        course.setDescription(courseDto.getDescription());
        course.setPrice(courseDto.getPrice());
        course.setDiscountPrice(courseDto.getDiscountPrice());
        course.setThumbnailUrl(courseDto.getThumbnailUrl());
        course.setCategory(courseDto.getCategory());
        course.setDurationInHours(courseDto.getDurationInHours());
        
        return courseRepository.save(course);
    }
    
    public Optional<Course> findById(Long id) {
        return courseRepository.findById(id);
    }
    
    public Page<Course> findPublishedCourses(Pageable pageable) {
        return courseRepository.findByStatus(Course.CourseStatus.PUBLISHED, pageable);
    }
    
    public Page<Course> findCoursesByCategory(Course.CourseCategory category, Pageable pageable) {
        return courseRepository.findPublishedCoursesByCategory(category, pageable);
    }
    
    public Page<Course> searchCourses(String keyword, Pageable pageable) {
        return courseRepository.searchPublishedCourses(keyword, pageable);
    }
    
    public Page<Course> findCoursesByPriceRange(BigDecimal minPrice, BigDecimal maxPrice, Pageable pageable) {
        return courseRepository.findPublishedCoursesByPriceRange(minPrice, maxPrice, pageable);
    }
    
    public Page<Course> findTopRatedCourses(Pageable pageable) {
        return courseRepository.findTopRatedCourses(pageable);
    }
    
    public Page<Course> findMostPopularCourses(Pageable pageable) {
        return courseRepository.findMostPopularCourses(pageable);
    }
    
    public Page<Course> findNewestCourses(Pageable pageable) {
        return courseRepository.findNewestCourses(pageable);
    }
    
    public List<Course> findCoursesByInstructor(User instructor) {
        return courseRepository.findByInstructor(instructor);
    }
    
    public Page<Course> findCoursesByInstructor(User instructor, Pageable pageable) {
        return courseRepository.findByInstructor(instructor, pageable);
    }
    
    public Course publishCourse(Long courseId, User instructor) {
        Course course = courseRepository.findById(courseId)
            .orElseThrow(() -> new RuntimeException("Course not found"));
        
        if (!course.getInstructor().getId().equals(instructor.getId())) {
            throw new RuntimeException("You can only publish your own courses");
        }
        
        course.setStatus(Course.CourseStatus.PUBLISHED);
        return courseRepository.save(course);
    }
    
    public Course blockCourse(Long courseId) {
        Course course = courseRepository.findById(courseId)
            .orElseThrow(() -> new RuntimeException("Course not found"));
        
        course.setStatus(Course.CourseStatus.BLOCKED);
        return courseRepository.save(course);
    }
    
    public void deleteCourse(Long courseId, User instructor) {
        Course course = courseRepository.findById(courseId)
            .orElseThrow(() -> new RuntimeException("Course not found"));
        
        if (!course.getInstructor().getId().equals(instructor.getId())) {
            throw new RuntimeException("You can only delete your own courses");
        }
        
        courseRepository.delete(course);
    }
    
    public long countCoursesByInstructor(User instructor) {
        return courseRepository.countByInstructor(instructor);
    }
    
    public long countCoursesByStatus(Course.CourseStatus status) {
        return courseRepository.countByStatus(status);
    }
    
    public boolean isStudentEnrolled(Long courseId, User student) {
        Course course = courseRepository.findById(courseId)
            .orElseThrow(() -> new RuntimeException("Course not found"));
        return enrollmentRepository.existsByStudentAndCourse(student, course);
    }
    
    public CourseDto convertToDto(Course course) {
        CourseDto dto = new CourseDto();
        dto.setId(course.getId());
        dto.setTitle(course.getTitle());
        dto.setDescription(course.getDescription());
        dto.setPrice(course.getPrice());
        dto.setDiscountPrice(course.getDiscountPrice());
        dto.setThumbnailUrl(course.getThumbnailUrl());
        dto.setStatus(course.getStatus());
        dto.setCategory(course.getCategory());
        dto.setDurationInHours(course.getDurationInHours());
        dto.setAverageRating(course.getAverageRating());
        dto.setTotalRatings(course.getTotalRatings());
        dto.setCreatedAt(course.getCreatedAt());
        dto.setUpdatedAt(course.getUpdatedAt());
        dto.setInstructorId(course.getInstructor().getId());
        dto.setInstructorName(course.getInstructor().getFirstName() + " " + course.getInstructor().getLastName());
        dto.setEnrollmentCount(course.getEnrollments().size());
        dto.setLessonCount(course.getLessons().size());
        
        return dto;
    }
}