package com.courseplatform.service;

import com.courseplatform.entity.CartItem;
import com.courseplatform.entity.Course;
import com.courseplatform.entity.User;
import com.courseplatform.repository.CartItemRepository;
import com.courseplatform.repository.CourseRepository;
import com.courseplatform.repository.EnrollmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@Transactional
public class CartService {
    
    @Autowired
    private CartItemRepository cartItemRepository;
    
    @Autowired
    private CourseRepository courseRepository;
    
    @Autowired
    private EnrollmentRepository enrollmentRepository;
    
    public CartItem addToCart(Long courseId, User user) {
        Course course = courseRepository.findById(courseId)
            .orElseThrow(() -> new RuntimeException("Course not found"));
        
        // Check if course is published
        if (course.getStatus() != Course.CourseStatus.PUBLISHED) {
            throw new RuntimeException("Course is not available for purchase");
        }
        
        // Check if user is already enrolled
        if (enrollmentRepository.existsByStudentAndCourse(user, course)) {
            throw new RuntimeException("You are already enrolled in this course");
        }
        
        // Check if course is already in cart
        if (cartItemRepository.existsByUserAndCourse(user, course)) {
            throw new RuntimeException("Course is already in your cart");
        }
        
        // Check if user is the instructor of the course
        if (course.getInstructor().getId().equals(user.getId())) {
            throw new RuntimeException("You cannot purchase your own course");
        }
        
        CartItem cartItem = new CartItem(user, course);
        return cartItemRepository.save(cartItem);
    }
    
    public void removeFromCart(Long courseId, User user) {
        Course course = courseRepository.findById(courseId)
            .orElseThrow(() -> new RuntimeException("Course not found"));
        
        cartItemRepository.deleteByUserAndCourse(user, course);
    }
    
    public List<CartItem> getCartItems(User user) {
        return cartItemRepository.findByUser(user);
    }
    
    public void clearCart(User user) {
        cartItemRepository.deleteByUser(user);
    }
    
    public long getCartItemCount(User user) {
        return cartItemRepository.countByUser(user);
    }
    
    public BigDecimal getCartTotal(User user) {
        List<CartItem> cartItems = cartItemRepository.findByUser(user);
        return cartItems.stream()
            .map(item -> item.getCourse().getEffectivePrice())
            .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
    
    public boolean isInCart(Long courseId, User user) {
        Course course = courseRepository.findById(courseId)
            .orElseThrow(() -> new RuntimeException("Course not found"));
        return cartItemRepository.existsByUserAndCourse(user, course);
    }
}