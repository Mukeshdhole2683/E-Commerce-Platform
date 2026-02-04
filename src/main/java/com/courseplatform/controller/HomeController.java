package com.courseplatform.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class HomeController {
    
    @GetMapping("/")
    @ResponseBody
    public String home() {
        return """
            <!DOCTYPE html>
            <html>
            <head>
                <title>Course E-Commerce Platform</title>
                <meta charset="UTF-8">
                <meta name="viewport" content="width=device-width, initial-scale=1.0">
                <meta http-equiv="refresh" content="2;url=/frontend">
                <style>
                    body { 
                        font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; 
                        margin: 0; 
                        padding: 20px; 
                        background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
                        color: white;
                        min-height: 100vh;
                        display: flex;
                        align-items: center;
                        justify-content: center;
                    }
                    .container { 
                        max-width: 800px; 
                        text-align: center;
                        background: rgba(255,255,255,0.1);
                        padding: 40px;
                        border-radius: 20px;
                        backdrop-filter: blur(10px);
                        border: 1px solid rgba(255,255,255,0.2);
                    }
                    h1 { 
                        font-size: 3rem;
                        margin-bottom: 20px;
                        text-shadow: 2px 2px 4px rgba(0,0,0,0.3);
                    }
                    .btn {
                        display: inline-block;
                        padding: 15px 30px;
                        margin: 10px;
                        background: #4CAF50;
                        color: white;
                        text-decoration: none;
                        border-radius: 10px;
                        font-weight: 600;
                        transition: all 0.3s;
                        border: 2px solid #4CAF50;
                    }
                    .btn:hover {
                        background: #45a049;
                        transform: translateY(-2px);
                    }
                    .btn-blue { background: #2196F3; border-color: #2196F3; }
                    .btn-blue:hover { background: #1976D2; }
                    .status { 
                        color: #4CAF50; 
                        font-weight: bold; 
                        font-size: 1.2rem;
                        margin-bottom: 30px;
                    }
                    .loading {
                        display: inline-block;
                        width: 20px;
                        height: 20px;
                        border: 3px solid rgba(255,255,255,0.3);
                        border-radius: 50%;
                        border-top-color: #fff;
                        animation: spin 1s ease-in-out infinite;
                        margin-right: 10px;
                    }
                    @keyframes spin {
                        to { transform: rotate(360deg); }
                    }
                </style>
            </head>
            <body>
                <div class="container">
                    <h1>🎓 CourseHub Platform</h1>
                    <div class="status">✅ Backend API Running Successfully!</div>
                    
                    <p style="font-size: 1.2rem; margin-bottom: 30px;">
                        <span class="loading"></span>
                        Redirecting to frontend application...
                    </p>
                    
                    <div style="margin: 30px 0;">
                        <a href="/frontend" class="btn">
                            🚀 Go to Frontend Now
                        </a>
                        <a href="/h2-console" class="btn btn-blue" target="_blank">
                            🗄️ Database Console
                        </a>
                    </div>
                    
                    <div style="background: rgba(255,255,255,0.1); padding: 20px; border-radius: 10px; margin: 20px 0; text-align: left;">
                        <h3>🔑 Demo Accounts</h3>
                        <p><strong>Student:</strong> alice.johnson@courseplatform.com / student123</p>
                        <p><strong>Instructor:</strong> john.doe@courseplatform.com / instructor123</p>
                        <p><strong>Admin:</strong> admin@courseplatform.com / admin123</p>
                    </div>
                    
                    <p style="margin-top: 30px; opacity: 0.8;">
                        🎉 Your Udemy-style course platform is ready!
                    </p>
                </div>
            </body>
            </html>
            """;
    }
    
    @GetMapping("/home")
    @ResponseBody
    public String homeAlias() {
        return home();
    }
}