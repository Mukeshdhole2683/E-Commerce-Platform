package com.courseplatform.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "courses")
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank
    @Column(length = 200)
    private String title;
    
    @Column(length = 2000)
    private String description;
    
    @NotNull
    @PositiveOrZero
    private BigDecimal price;
    
    @PositiveOrZero
    private BigDecimal discountPrice;
    
    private String thumbnailUrl;
    
    @Enumerated(EnumType.STRING)
    private CourseStatus status = CourseStatus.DRAFT;
    
    @Enumerated(EnumType.STRING)
    private CourseCategory category;
    
    private Integer durationInHours;
    
    private Double averageRating = 0.0;
    private Integer totalRatings = 0;
    
    @Column(updatable = false)
    private LocalDateTime createdAt;
    
    private LocalDateTime updatedAt;
    
    // Relationships
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "instructor_id", nullable = false)
    private User instructor;
    
    @OneToMany(mappedBy = "course", cascade = CascadeType.ALL)
    private Set<Lesson> lessons = new HashSet<>();
    
    @OneToMany(mappedBy = "course", cascade = CascadeType.ALL)
    private Set<Enrollment> enrollments = new HashSet<>();
    
    @OneToMany(mappedBy = "course", cascade = CascadeType.ALL)
    private Set<Review> reviews = new HashSet<>();
    
    @OneToMany(mappedBy = "course", cascade = CascadeType.ALL)
    private Set<CartItem> cartItems = new HashSet<>();
    
    public enum CourseStatus {
        DRAFT, PUBLISHED, BLOCKED
    }
    
    public enum CourseCategory {
        PROGRAMMING, DATA_SCIENCE, BUSINESS, DESIGN, MARKETING, MUSIC, PHOTOGRAPHY, HEALTH, LANGUAGE
    }
    
    // Constructors
    public Course() {}
    
    public Course(String title, String description, BigDecimal price, User instructor, CourseCategory category) {
        this.title = title;
        this.description = description;
        this.price = price;
        this.instructor = instructor;
        this.category = category;
    }
    
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }
    
    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
    
    // Helper methods
    public BigDecimal getEffectivePrice() {
        return discountPrice != null && discountPrice.compareTo(BigDecimal.ZERO) > 0 ? discountPrice : price;
    }
    
    public boolean isPublished() {
        return status == CourseStatus.PUBLISHED;
    }
    
    public int getEnrollmentCount() {
        return enrollments.size();
    }
    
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
    
    public CourseStatus getStatus() { return status; }
    public void setStatus(CourseStatus status) { this.status = status; }
    
    public CourseCategory getCategory() { return category; }
    public void setCategory(CourseCategory category) { this.category = category; }
    
    public Integer getDurationInHours() { return durationInHours; }
    public void setDurationInHours(Integer durationInHours) { this.durationInHours = durationInHours; }
    
    public Double getAverageRating() { return averageRating; }
    public void setAverageRating(Double averageRating) { this.averageRating = averageRating; }
    
    public Integer getTotalRatings() { return totalRatings; }
    public void setTotalRatings(Integer totalRatings) { this.totalRatings = totalRatings; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    
    public User getInstructor() { return instructor; }
    public void setInstructor(User instructor) { this.instructor = instructor; }
    
    public Set<Lesson> getLessons() { return lessons; }
    public Set<Enrollment> getEnrollments() { return enrollments; }
    public Set<Review> getReviews() { return reviews; }
    public Set<CartItem> getCartItems() { return cartItems; }
}