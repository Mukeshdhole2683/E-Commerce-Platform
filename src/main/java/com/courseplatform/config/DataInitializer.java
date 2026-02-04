package com.courseplatform.config;

import com.courseplatform.entity.Course;
import com.courseplatform.entity.User;
import com.courseplatform.repository.CourseRepository;
import com.courseplatform.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class DataInitializer implements CommandLineRunner {
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private CourseRepository courseRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Override
    public void run(String... args) throws Exception {
        if (userRepository.count() == 0) {
            initializeData();
        }
    }
    
    private void initializeData() {
        // Create Admin
        User admin = new User();
        admin.setFirstName("Admin");
        admin.setLastName("User");
        admin.setEmail("admin@courseplatform.com");
        admin.setPassword(passwordEncoder.encode("admin123"));
        admin.setRole(User.Role.ADMIN);
        userRepository.save(admin);
        
        // Create Instructors
        User instructor1 = new User();
        instructor1.setFirstName("John");
        instructor1.setLastName("Doe");
        instructor1.setEmail("john.doe@courseplatform.com");
        instructor1.setPassword(passwordEncoder.encode("instructor123"));
        instructor1.setRole(User.Role.INSTRUCTOR);
        userRepository.save(instructor1);
        
        User instructor2 = new User();
        instructor2.setFirstName("Jane");
        instructor2.setLastName("Smith");
        instructor2.setEmail("jane.smith@courseplatform.com");
        instructor2.setPassword(passwordEncoder.encode("instructor123"));
        instructor2.setRole(User.Role.INSTRUCTOR);
        userRepository.save(instructor2);
        
        // Create Students
        User student1 = new User();
        student1.setFirstName("Alice");
        student1.setLastName("Johnson");
        student1.setEmail("alice.johnson@courseplatform.com");
        student1.setPassword(passwordEncoder.encode("student123"));
        student1.setRole(User.Role.STUDENT);
        userRepository.save(student1);
        
        User student2 = new User();
        student2.setFirstName("Bob");
        student2.setLastName("Wilson");
        student2.setEmail("bob.wilson@courseplatform.com");
        student2.setPassword(passwordEncoder.encode("student123"));
        student2.setRole(User.Role.STUDENT);
        userRepository.save(student2);
        
        // Create Sample Courses
        Course course1 = new Course();
        course1.setTitle("Complete Java Programming Masterclass");
        course1.setDescription("Learn Java programming from basics to advanced concepts including OOP, Collections, Multithreading, and more.");
        course1.setPrice(new BigDecimal("99.99"));
        course1.setDiscountPrice(new BigDecimal("79.99"));
        course1.setCategory(Course.CourseCategory.PROGRAMMING);
        course1.setDurationInHours(40);
        course1.setInstructor(instructor1);
        course1.setStatus(Course.CourseStatus.PUBLISHED);
        course1.setAverageRating(4.5);
        course1.setTotalRatings(150);
        courseRepository.save(course1);
        
        Course course2 = new Course();
        course2.setTitle("Data Structures and Algorithms in Python");
        course2.setDescription("Master DSA concepts with Python implementation. Perfect for coding interviews and competitive programming.");
        course2.setPrice(new BigDecimal("89.99"));
        course2.setCategory(Course.CourseCategory.PROGRAMMING);
        course2.setDurationInHours(35);
        course2.setInstructor(instructor2);
        course2.setStatus(Course.CourseStatus.PUBLISHED);
        course2.setAverageRating(4.7);
        course2.setTotalRatings(200);
        courseRepository.save(course2);
        
        Course course3 = new Course();
        course3.setTitle("Machine Learning Fundamentals");
        course3.setDescription("Introduction to Machine Learning with practical examples using Python, scikit-learn, and TensorFlow.");
        course3.setPrice(new BigDecimal("129.99"));
        course3.setDiscountPrice(new BigDecimal("99.99"));
        course3.setCategory(Course.CourseCategory.DATA_SCIENCE);
        course3.setDurationInHours(50);
        course3.setInstructor(instructor1);
        course3.setStatus(Course.CourseStatus.PUBLISHED);
        course3.setAverageRating(4.3);
        course3.setTotalRatings(85);
        courseRepository.save(course3);
        
        Course course4 = new Course();
        course4.setTitle("Digital Marketing Strategy");
        course4.setDescription("Learn modern digital marketing techniques including SEO, SEM, Social Media Marketing, and Analytics.");
        course4.setPrice(new BigDecimal("79.99"));
        course4.setCategory(Course.CourseCategory.MARKETING);
        course4.setDurationInHours(25);
        course4.setInstructor(instructor2);
        course4.setStatus(Course.CourseStatus.PUBLISHED);
        course4.setAverageRating(4.2);
        course4.setTotalRatings(120);
        courseRepository.save(course4);
        
        Course course5 = new Course();
        course5.setTitle("UI/UX Design Principles");
        course5.setDescription("Master the fundamentals of user interface and user experience design with hands-on projects.");
        course5.setPrice(new BigDecimal("69.99"));
        course5.setCategory(Course.CourseCategory.DESIGN);
        course5.setDurationInHours(30);
        course5.setInstructor(instructor1);
        course5.setStatus(Course.CourseStatus.PUBLISHED);
        course5.setAverageRating(4.6);
        course5.setTotalRatings(95);
        courseRepository.save(course5);
        
        System.out.println("Sample data initialized successfully!");
        System.out.println("Admin: admin@courseplatform.com / admin123");
        System.out.println("Instructor: john.doe@courseplatform.com / instructor123");
        System.out.println("Student: alice.johnson@courseplatform.com / student123");
    }
}