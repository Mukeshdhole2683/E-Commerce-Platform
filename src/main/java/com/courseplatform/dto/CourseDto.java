package com.courseplatform.dto;

import com.courseplatform.entity.Course;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class CourseDto {
    
    private Long id;
    
    @NotBlank(message = "Title is required")
    private String title;
    
    private String description;
    
    @NotNull(message = "Price is required")
    @PositiveOrZero(message = "Price must be positive or zero")
    private BigDecimal price;
    
    @PositiveOrZero(message = "Discount price must be positive or zero")
    private BigDecimal discountPrice;
    
    private String thumbnailUrl;
    
    private Course.CourseStatus status;
    
    @NotNull(message = "Category is required")
    private Course.CourseCategory category;
    
    private Integer durationInHours;
    
    private Double averageRating;
    
    private Integer totalRatings;
    
    private LocalDateTime createdAt;
    
    private LocalDateTime updatedAt;
    
    // Instructor info
    private Long instructorId;
    private String instructorName;
    
    // Additional info
    private Integer enrollmentCount;
    private Integer lessonCount;
    
    // Constructors
    public CourseDto() {}
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
    
    public BigDecimal getDiscountPrice() { return discountPrice; }
    public void setDiscountPrice(BigDecimal discountPrice) { this.discountPrice = discountPrice; }
    
    public String getThumbnailUrl() { return thumbnailUrl; }
    public void setThumbnailUrl(String thumbnailUrl) { this.thumbnailUrl = thumbnailUrl; }
    
    public Course.CourseStatus getStatus() { return status; }
    public void setStatus(Course.CourseStatus status) { this.status = status; }
    
    public Course.CourseCategory getCategory() { return category; }
    public void setCategory(Course.CourseCategory category) { this.category = category; }
    
    public Integer getDurationInHours() { return durationInHours; }
    public void setDurationInHours(Integer durationInHours) { this.durationInHours = durationInHours; }
    
    public Double getAverageRating() { return averageRating; }
    public void setAverageRating(Double averageRating) { this.averageRating = averageRating; }
    
    public Integer getTotalRatings() { return totalRatings; }
    public void setTotalRatings(Integer totalRatings) { this.totalRatings = totalRatings; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
    
    public Long getInstructorId() { return instructorId; }
    public void setInstructorId(Long instructorId) { this.instructorId = instructorId; }
    
    public String getInstructorName() { return instructorName; }
    public void setInstructorName(String instructorName) { this.instructorName = instructorName; }
    
    public Integer getEnrollmentCount() { return enrollmentCount; }
    public void setEnrollmentCount(Integer enrollmentCount) { this.enrollmentCount = enrollmentCount; }
    
    public Integer getLessonCount() { return lessonCount; }
    public void setLessonCount(Integer lessonCount) { this.lessonCount = lessonCount; }
}