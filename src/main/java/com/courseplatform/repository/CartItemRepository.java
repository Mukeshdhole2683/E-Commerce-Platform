package com.courseplatform.repository;

import com.courseplatform.entity.CartItem;
import com.courseplatform.entity.Course;
import com.courseplatform.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CartItemRepository extends JpaRepository<CartItem, Long> {
    
    List<CartItem> findByUser(User user);
    
    Optional<CartItem> findByUserAndCourse(User user, Course course);
    
    boolean existsByUserAndCourse(User user, Course course);
    
    void deleteByUserAndCourse(User user, Course course);
    
    void deleteByUser(User user);
    
    @Query("SELECT COUNT(ci) FROM CartItem ci WHERE ci.user = :user")
    long countByUser(@Param("user") User user);
    
    @Query("SELECT SUM(c.price) FROM CartItem ci JOIN ci.course c WHERE ci.user = :user")
    Double getTotalCartValue(@Param("user") User user);
}