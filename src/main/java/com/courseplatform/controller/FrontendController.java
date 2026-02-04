package com.courseplatform.controller;

import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Controller
public class FrontendController {
    
    @GetMapping("/frontend")
    @ResponseBody
    public ResponseEntity<String> serveFrontend() {
        try {
            // Try to read the frontend HTML file
            Path frontendPath = Paths.get("frontend-static/index.html");
            if (Files.exists(frontendPath)) {
                String content = Files.readString(frontendPath);
                return ResponseEntity.ok()
                    .contentType(MediaType.TEXT_HTML)
                    .body(content);
            }
        } catch (IOException e) {
            // If file reading fails, return embedded HTML
        }
        
        // Fallback to embedded HTML
        return ResponseEntity.ok()
            .contentType(MediaType.TEXT_HTML)
            .body(getEmbeddedFrontendHTML());
    }
    
    @GetMapping("/app")
    @ResponseBody
    public ResponseEntity<String> serveApp() {
        return serveFrontend();
    }
    
    private String getEmbeddedFrontendHTML() {
        return """
            <!DOCTYPE html>
            <html lang="en">
            <head>
                <meta charset="UTF-8">
                <meta name="viewport" content="width=device-width, initial-scale=1.0">
                <title>CourseHub - Learn Without Limits</title>
                <link href="https://fonts.googleapis.com/css2?family=Inter:wght@300;400;500;600;700&display=swap" rel="stylesheet">
                <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">
                <style>
                    * {
                        margin: 0;
                        padding: 0;
                        box-sizing: border-box;
                    }

                    body {
                        font-family: 'Inter', sans-serif;
                        line-height: 1.6;
                        color: #1a202c;
                        background-color: #f8fafc;
                    }

                    .container {
                        max-width: 1200px;
                        margin: 0 auto;
                        padding: 0 20px;
                    }

                    /* Header */
                    .header {
                        background: white;
                        box-shadow: 0 2px 10px rgba(0,0,0,0.1);
                        position: sticky;
                        top: 0;
                        z-index: 100;
                    }

                    .nav {
                        display: flex;
                        justify-content: space-between;
                        align-items: center;
                        padding: 1rem 0;
                    }

                    .logo {
                        display: flex;
                        align-items: center;
                        gap: 0.5rem;
                        text-decoration: none;
                        color: #1a202c;
                    }

                    .logo-icon {
                        width: 40px;
                        height: 40px;
                        background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
                        border-radius: 8px;
                        display: flex;
                        align-items: center;
                        justify-content: center;
                        color: white;
                        font-weight: bold;
                        font-size: 1.2rem;
                    }

                    .logo-text {
                        font-size: 1.5rem;
                        font-weight: 700;
                    }

                    .nav-links {
                        display: flex;
                        align-items: center;
                        gap: 2rem;
                    }

                    .nav-links a {
                        text-decoration: none;
                        color: #4a5568;
                        font-weight: 500;
                        transition: color 0.2s;
                    }

                    .nav-links a:hover {
                        color: #667eea;
                    }

                    .btn {
                        display: inline-flex;
                        align-items: center;
                        gap: 0.5rem;
                        padding: 0.75rem 1.5rem;
                        border: none;
                        border-radius: 8px;
                        font-weight: 600;
                        text-decoration: none;
                        cursor: pointer;
                        transition: all 0.2s;
                    }

                    .btn-primary {
                        background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
                        color: white;
                    }

                    .btn-primary:hover {
                        transform: translateY(-2px);
                        box-shadow: 0 8px 25px rgba(102, 126, 234, 0.3);
                    }

                    .btn-outline {
                        background: transparent;
                        color: #667eea;
                        border: 2px solid #667eea;
                    }

                    .btn-outline:hover {
                        background: #667eea;
                        color: white;
                    }

                    /* Hero Section */
                    .hero {
                        background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
                        color: white;
                        padding: 5rem 0;
                    }

                    .hero-content {
                        display: grid;
                        grid-template-columns: 1fr 1fr;
                        gap: 3rem;
                        align-items: center;
                    }

                    .hero-text h1 {
                        font-size: 3.5rem;
                        font-weight: 700;
                        margin-bottom: 1.5rem;
                        line-height: 1.2;
                    }

                    .hero-text .highlight {
                        background: linear-gradient(45deg, #ffd700, #ff8c00);
                        -webkit-background-clip: text;
                        -webkit-text-fill-color: transparent;
                        background-clip: text;
                    }

                    .hero-text p {
                        font-size: 1.25rem;
                        margin-bottom: 2rem;
                        opacity: 0.9;
                    }

                    .hero-buttons {
                        display: flex;
                        gap: 1rem;
                        flex-wrap: wrap;
                    }

                    .hero-stats {
                        background: rgba(255,255,255,0.1);
                        backdrop-filter: blur(10px);
                        border-radius: 16px;
                        padding: 2rem;
                        border: 1px solid rgba(255,255,255,0.2);
                    }

                    .stats-grid {
                        display: grid;
                        grid-template-columns: 1fr 1fr;
                        gap: 1.5rem;
                        margin-bottom: 1.5rem;
                    }

                    .stat-item {
                        text-align: center;
                    }

                    .stat-icon {
                        font-size: 1.5rem;
                        margin-bottom: 0.5rem;
                        color: #ffd700;
                    }

                    .stat-value {
                        font-size: 1.5rem;
                        font-weight: 700;
                        margin-bottom: 0.25rem;
                    }

                    .stat-label {
                        font-size: 0.875rem;
                        opacity: 0.8;
                    }

                    /* Courses Section */
                    .courses {
                        padding: 4rem 0;
                    }

                    .section-header {
                        text-align: center;
                        margin-bottom: 3rem;
                    }

                    .section-header h2 {
                        font-size: 2.5rem;
                        font-weight: 700;
                        margin-bottom: 1rem;
                        color: #1a202c;
                    }

                    .courses-grid {
                        display: grid;
                        grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
                        gap: 2rem;
                    }

                    .course-card {
                        background: white;
                        border-radius: 12px;
                        overflow: hidden;
                        box-shadow: 0 4px 6px rgba(0,0,0,0.05);
                        transition: transform 0.3s, box-shadow 0.3s;
                        text-decoration: none;
                        color: inherit;
                        cursor: pointer;
                    }

                    .course-card:hover {
                        transform: translateY(-4px);
                        box-shadow: 0 12px 24px rgba(0,0,0,0.1);
                    }

                    .course-image {
                        height: 200px;
                        background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
                        display: flex;
                        align-items: center;
                        justify-content: center;
                        color: white;
                        font-size: 3rem;
                        font-weight: bold;
                        position: relative;
                    }

                    .course-badge {
                        position: absolute;
                        top: 1rem;
                        left: 1rem;
                        background: rgba(255,255,255,0.9);
                        color: #667eea;
                        padding: 0.25rem 0.75rem;
                        border-radius: 20px;
                        font-size: 0.75rem;
                        font-weight: 600;
                    }

                    .course-content {
                        padding: 1.5rem;
                    }

                    .course-title {
                        font-size: 1.125rem;
                        font-weight: 600;
                        margin-bottom: 0.5rem;
                        color: #1a202c;
                    }

                    .course-instructor {
                        color: #4a5568;
                        font-size: 0.875rem;
                        margin-bottom: 1rem;
                    }

                    .course-stats {
                        display: flex;
                        align-items: center;
                        gap: 1rem;
                        margin-bottom: 1rem;
                        font-size: 0.875rem;
                        color: #4a5568;
                    }

                    .course-rating {
                        display: flex;
                        align-items: center;
                        gap: 0.25rem;
                    }

                    .stars {
                        color: #ffd700;
                    }

                    .course-price {
                        display: flex;
                        align-items: center;
                        justify-content: space-between;
                    }

                    .price-current {
                        font-size: 1.5rem;
                        font-weight: 700;
                        color: #1a202c;
                    }

                    .price-original {
                        font-size: 1rem;
                        color: #4a5568;
                        text-decoration: line-through;
                        margin-left: 0.5rem;
                    }

                    /* Modal */
                    .modal {
                        display: none;
                        position: fixed;
                        top: 0;
                        left: 0;
                        width: 100%;
                        height: 100%;
                        background: rgba(0,0,0,0.5);
                        z-index: 1000;
                        align-items: center;
                        justify-content: center;
                    }

                    .modal.active {
                        display: flex;
                    }

                    .modal-content {
                        background: white;
                        padding: 2rem;
                        border-radius: 12px;
                        width: 90%;
                        max-width: 400px;
                        position: relative;
                    }

                    .modal-close {
                        position: absolute;
                        top: 1rem;
                        right: 1rem;
                        background: none;
                        border: none;
                        font-size: 1.5rem;
                        cursor: pointer;
                        color: #4a5568;
                    }

                    .form-group {
                        margin-bottom: 1rem;
                    }

                    .form-label {
                        display: block;
                        margin-bottom: 0.5rem;
                        font-weight: 500;
                        color: #2d3748;
                    }

                    .form-input {
                        width: 100%;
                        padding: 0.75rem;
                        border: 2px solid #e2e8f0;
                        border-radius: 8px;
                        font-size: 1rem;
                        transition: border-color 0.2s;
                    }

                    .form-input:focus {
                        outline: none;
                        border-color: #667eea;
                    }

                    .success-message {
                        background: #d4edda;
                        color: #155724;
                        padding: 1rem;
                        border-radius: 8px;
                        margin-bottom: 1rem;
                        border: 1px solid #c3e6cb;
                    }

                    /* Responsive */
                    @media (max-width: 768px) {
                        .hero-content {
                            grid-template-columns: 1fr;
                            text-align: center;
                        }

                        .hero-text h1 {
                            font-size: 2.5rem;
                        }

                        .nav-links {
                            display: none;
                        }
                    }
                </style>
            </head>
            <body>
                <!-- Header -->
                <header class="header">
                    <nav class="nav container">
                        <a href="#" class="logo">
                            <div class="logo-icon">C</div>
                            <span class="logo-text">CourseHub</span>
                        </a>
                        <div class="nav-links" id="navLinks">
                            <a href="#courses">Courses</a>
                            <a href="#" onclick="openLoginModal()">Login</a>
                            <a href="#" class="btn btn-primary">Sign Up</a>
                        </div>
                    </nav>
                </header>

                <!-- Hero Section -->
                <section class="hero">
                    <div class="container">
                        <div class="hero-content">
                            <div class="hero-text">
                                <h1>Learn Without <span class="highlight">Limits</span></h1>
                                <p>Discover thousands of courses from expert instructors. Build skills that matter for your career and personal growth.</p>
                                <div class="hero-buttons">
                                    <a href="#courses" class="btn btn-primary">Explore Courses</a>
                                    <a href="#" class="btn btn-outline">Start Learning Today</a>
                                </div>
                            </div>
                            <div class="hero-stats">
                                <div class="stats-grid">
                                    <div class="stat-item">
                                        <div class="stat-icon"><i class="fas fa-users"></i></div>
                                        <div class="stat-value">50,000+</div>
                                        <div class="stat-label">Students</div>
                                    </div>
                                    <div class="stat-item">
                                        <div class="stat-icon"><i class="fas fa-play"></i></div>
                                        <div class="stat-value">1,000+</div>
                                        <div class="stat-label">Courses</div>
                                    </div>
                                    <div class="stat-item">
                                        <div class="stat-icon"><i class="fas fa-star"></i></div>
                                        <div class="stat-value">4.8/5</div>
                                        <div class="stat-label">Rating</div>
                                    </div>
                                    <div class="stat-item">
                                        <div class="stat-icon"><i class="fas fa-chart-line"></i></div>
                                        <div class="stat-value">95%</div>
                                        <div class="stat-label">Success Rate</div>
                                    </div>
                                </div>
                                <p style="text-align: center; opacity: 0.8;">Join thousands of learners worldwide</p>
                            </div>
                        </div>
                    </div>
                </section>

                <!-- Featured Courses -->
                <section class="courses" id="courses">
                    <div class="container">
                        <div class="section-header">
                            <h2>Featured Courses</h2>
                            <p>Hand-picked courses from our expert instructors</p>
                        </div>
                        <div class="courses-grid" id="coursesGrid">
                            <!-- Courses will be loaded here -->
                        </div>
                    </div>
                </section>

                <!-- Login Modal -->
                <div class="modal" id="loginModal">
                    <div class="modal-content">
                        <button class="modal-close" onclick="closeLoginModal()">&times;</button>
                        <h2 style="margin-bottom: 1rem;">Welcome Back</h2>
                        <p style="margin-bottom: 2rem; color: #4a5568;">Sign in to your account</p>
                        
                        <div id="loginSuccess" class="success-message" style="display: none;">
                            Login successful! Welcome back!
                        </div>
                        
                        <!-- Demo Accounts -->
                        <div style="background: #ebf8ff; border: 1px solid #bee3f8; border-radius: 8px; padding: 1rem; margin-bottom: 1.5rem;">
                            <h4 style="color: #2b6cb0; margin-bottom: 0.5rem;">Demo Accounts:</h4>
                            <div style="font-size: 0.875rem; color: #2c5282;">
                                <p><strong>Student:</strong> alice.johnson@courseplatform.com / student123</p>
                                <p><strong>Instructor:</strong> john.doe@courseplatform.com / instructor123</p>
                                <p><strong>Admin:</strong> admin@courseplatform.com / admin123</p>
                            </div>
                        </div>

                        <form onsubmit="handleLogin(event)">
                            <div class="form-group">
                                <label class="form-label">Email</label>
                                <input type="email" class="form-input" id="loginEmail" placeholder="Enter your email" required>
                            </div>
                            <div class="form-group">
                                <label class="form-label">Password</label>
                                <input type="password" class="form-input" id="loginPassword" placeholder="Enter your password" required>
                            </div>
                            <button type="submit" class="btn btn-primary" style="width: 100%; margin-top: 1rem;">
                                Sign In
                            </button>
                        </form>
                        
                        <p style="text-align: center; margin-top: 1rem; color: #4a5568;">
                            Don't have an account? <a href="#" style="color: #667eea;">Sign up</a>
                        </p>
                    </div>
                </div>

                <script>
                    // API Base URL
                    const API_BASE_URL = window.location.origin + '/api';

                    // Load courses on page load
                    document.addEventListener('DOMContentLoaded', function() {
                        loadCourses();
                        checkLoginStatus();
                    });

                    // Check if user is logged in
                    function checkLoginStatus() {
                        const token = localStorage.getItem('token');
                        const user = localStorage.getItem('user');
                        
                        if (token && user) {
                            updateUIForLoggedInUser(JSON.parse(user));
                        }
                    }

                    // Load courses from API
                    async function loadCourses() {
                        try {
                            const response = await fetch(`${API_BASE_URL}/courses/public?page=0&size=6`);
                            const data = await response.json();
                            const courses = data.content || data;
                            
                            const coursesGrid = document.getElementById('coursesGrid');
                            coursesGrid.innerHTML = '';
                            
                            courses.forEach(course => {
                                const courseCard = createCourseCard(course);
                                coursesGrid.appendChild(courseCard);
                            });
                        } catch (error) {
                            console.error('Error loading courses:', error);
                            loadSampleCourses();
                        }
                    }

                    // Create course card element
                    function createCourseCard(course) {
                        const card = document.createElement('div');
                        card.className = 'course-card';
                        card.onclick = () => showCourseDetail(course);
                        
                        const price = course.discountPrice || course.price;
                        const originalPrice = course.discountPrice ? course.price : null;
                        
                        card.innerHTML = `
                            <div class="course-image">
                                ${course.title.charAt(0)}
                                <div class="course-badge">${course.category.replace('_', ' ')}</div>
                            </div>
                            <div class="course-content">
                                <h3 class="course-title">${course.title}</h3>
                                <p class="course-instructor">By ${course.instructor?.firstName || 'Expert'} ${course.instructor?.lastName || 'Instructor'}</p>
                                <div class="course-stats">
                                    <div class="course-rating">
                                        <span class="stars">★★★★★</span>
                                        <span>${course.averageRating?.toFixed(1) || '4.5'}</span>
                                    </div>
                                    <span><i class="fas fa-clock"></i> ${course.durationInHours || 10}h</span>
                                    <span><i class="fas fa-users"></i> ${course.totalRatings || 100}</span>
                                </div>
                                <div class="course-price">
                                    <div>
                                        <span class="price-current">$${price}</span>
                                        ${originalPrice ? `<span class="price-original">$${originalPrice}</span>` : ''}
                                    </div>
                                </div>
                            </div>
                        `;
                        
                        return card;
                    }

                    // Load sample courses if API fails
                    function loadSampleCourses() {
                        const sampleCourses = [
                            {
                                id: 1,
                                title: "Complete Java Programming Masterclass",
                                price: 99.99,
                                discountPrice: 79.99,
                                category: "PROGRAMMING",
                                durationInHours: 40,
                                averageRating: 4.8,
                                totalRatings: 150,
                                instructor: { firstName: "John", lastName: "Doe" }
                            },
                            {
                                id: 2,
                                title: "Data Structures and Algorithms in Python",
                                price: 89.99,
                                category: "PROGRAMMING",
                                durationInHours: 35,
                                averageRating: 4.7,
                                totalRatings: 200,
                                instructor: { firstName: "Jane", lastName: "Smith" }
                            },
                            {
                                id: 3,
                                title: "Machine Learning Fundamentals",
                                price: 129.99,
                                discountPrice: 99.99,
                                category: "DATA_SCIENCE",
                                durationInHours: 50,
                                averageRating: 4.6,
                                totalRatings: 85,
                                instructor: { firstName: "Mike", lastName: "Johnson" }
                            }
                        ];

                        const coursesGrid = document.getElementById('coursesGrid');
                        coursesGrid.innerHTML = '';
                        
                        sampleCourses.forEach(course => {
                            const courseCard = createCourseCard(course);
                            coursesGrid.appendChild(courseCard);
                        });
                    }

                    // Modal functions
                    function openLoginModal() {
                        document.getElementById('loginModal').classList.add('active');
                    }

                    function closeLoginModal() {
                        document.getElementById('loginModal').classList.remove('active');
                    }

                    // Handle login
                    async function handleLogin(event) {
                        event.preventDefault();
                        
                        const email = document.getElementById('loginEmail').value;
                        const password = document.getElementById('loginPassword').value;
                        
                        try {
                            const response = await fetch(`${API_BASE_URL}/auth/login`, {
                                method: 'POST',
                                headers: {
                                    'Content-Type': 'application/json',
                                },
                                body: JSON.stringify({ email, password })
                            });
                            
                            if (response.ok) {
                                const data = await response.json();
                                localStorage.setItem('token', data.token);
                                localStorage.setItem('user', JSON.stringify(data));
                                
                                // Show success message
                                document.getElementById('loginSuccess').style.display = 'block';
                                
                                setTimeout(() => {
                                    closeLoginModal();
                                    updateUIForLoggedInUser(data);
                                }, 1500);
                            } else {
                                const error = await response.json();
                                alert(error.error || 'Login failed');
                            }
                        } catch (error) {
                            console.error('Login error:', error);
                            alert('Login failed. Please try again.');
                        }
                    }

                    // Update UI for logged in user
                    function updateUIForLoggedInUser(user) {
                        const navLinks = document.getElementById('navLinks');
                        navLinks.innerHTML = `
                            <a href="#courses">Courses</a>
                            <a href="#" onclick="showCart()">Cart</a>
                            <a href="#" onclick="showDashboard()">Dashboard</a>
                            <span style="color: #667eea; font-weight: 600;">Welcome, ${user.firstName}!</span>
                            <a href="#" onclick="logout()" class="btn btn-outline">Logout</a>
                        `;
                    }

                    // Show course detail
                    function showCourseDetail(course) {
                        const isLoggedIn = localStorage.getItem('token');
                        if (isLoggedIn) {
                            if (confirm(`Course: ${course.title}\\n\\nPrice: $${course.discountPrice || course.price}\\nDuration: ${course.durationInHours || 10} hours\\n\\nWould you like to add this course to your cart?`)) {
                                addToCart(course.id);
                            }
                        } else {
                            alert(`Course: ${course.title}\\n\\nPrice: $${course.discountPrice || course.price}\\nDuration: ${course.durationInHours || 10} hours\\n\\nPlease login to purchase this course!`);
                            openLoginModal();
                        }
                    }

                    // Add to cart
                    async function addToCart(courseId) {
                        try {
                            const token = localStorage.getItem('token');
                            const response = await fetch(`${API_BASE_URL}/cart/add/${courseId}`, {
                                method: 'POST',
                                headers: {
                                    'Authorization': `Bearer ${token}`,
                                    'Content-Type': 'application/json',
                                }
                            });
                            
                            if (response.ok) {
                                alert('Course added to cart successfully!');
                            } else {
                                const error = await response.json();
                                alert(error.error || 'Failed to add course to cart');
                            }
                        } catch (error) {
                            console.error('Add to cart error:', error);
                            alert('Failed to add course to cart');
                        }
                    }

                    // Show cart
                    function showCart() {
                        alert('Cart functionality - This would show your cart with selected courses. Use the API endpoints to implement full cart management.');
                    }

                    // Show dashboard
                    function showDashboard() {
                        alert('Dashboard - This would show your purchased courses and learning progress. Use the API endpoints to implement full dashboard functionality.');
                    }

                    // Logout
                    function logout() {
                        localStorage.removeItem('token');
                        localStorage.removeItem('user');
                        location.reload();
                    }

                    // Close modal when clicking outside
                    document.getElementById('loginModal').addEventListener('click', function(e) {
                        if (e.target === this) {
                            closeLoginModal();
                        }
                    });
                </script>
            </body>
            </html>
            """;
    }
}