package com.courseplatform.repository;

import com.courseplatform.entity.Course;
import com.courseplatform.entity.Enrollment;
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
public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {
    
    Optional<Enrollment> findByStudentAndCourse(User student, Course course);
    
    boolean existsByStudentAndCourse(User student, Course course);
    
    List<Enrollment> findByStudent(User student);
    
    Page<Enrollment> findByStudent(User student, Pageable pageable);
    
    List<Enrollment> findByCourse(Course course);
    
    Page<Enrollment> findByCourse(Course course, Pageable pageable);
    
    @Query("SELECT e FROM Enrollment e WHERE e.student = :student AND e.completed = true")
    List<Enrollment> findCompletedEnrollmentsByStudent(@Param("student") User student);
    
    @Query("SELECT e FROM Enrollment e WHERE e.student = :student AND e.completed = false")
    List<Enrollment> findInProgressEnrollmentsByStudent(@Param("student") User student);
    
    @Query("SELECT COUNT(e) FROM Enrollment e WHERE e.course = :course")
    long countByCourse(@Param("course") Course course);
    
    @Query("SELECT COUNT(e) FROM Enrollment e WHERE e.student = :student")
    long countByStudent(@Param("student") User student);
    
    @Query("SELECT e FROM Enrollment e WHERE e.course.instructor = :instructor")
    List<Enrollment> findByInstructor(@Param("instructor") User instructor);
    
    @Query("SELECT COUNT(e) FROM Enrollment e WHERE e.course.instructor = :instructor")
    long countByInstructor(@Param("instructor") User instructor);
}