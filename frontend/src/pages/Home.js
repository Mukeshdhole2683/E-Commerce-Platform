import React, { useState, useEffect } from 'react';
import { Link } from 'react-router-dom';
import { coursesAPI } from '../services/api';
import CourseCard from '../components/CourseCard';
import { FiArrowRight, FiPlay, FiStar, FiUsers, FiTrendingUp } from 'react-icons/fi';

const Home = () => {
  const [featuredCourses, setFeaturedCourses] = useState([]);
  const [popularCourses, setPopularCourses] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    fetchCourses();
  }, []);

  const fetchCourses = async () => {
    try {
      const [featuredResponse, popularResponse] = await Promise.all([
        coursesAPI.getPublicCourses({ page: 0, size: 6 }),
        coursesAPI.getPopularCourses()
      ]);
      
      setFeaturedCourses(featuredResponse.data.content || featuredResponse.data);
      setPopularCourses(popularResponse.data.slice(0, 4));
    } catch (error) {
      console.error('Error fetching courses:', error);
    } finally {
      setLoading(false);
    }
  };

  const categories = [
    { name: 'Programming', icon: '💻', category: 'PROGRAMMING', color: 'from-blue-500 to-blue-600' },
    { name: 'Data Science', icon: '📊', category: 'DATA_SCIENCE', color: 'from-green-500 to-green-600' },
    { name: 'Design', icon: '🎨', category: 'DESIGN', color: 'from-purple-500 to-purple-600' },
    { name: 'Marketing', icon: '📈', category: 'MARKETING', color: 'from-orange-500 to-orange-600' },
  ];

  const stats = [
    { icon: FiUsers, label: 'Students', value: '50,000+' },
    { icon: FiPlay, label: 'Courses', value: '1,000+' },
    { icon: FiStar, label: 'Rating', value: '4.8/5' },
    { icon: FiTrendingUp, label: 'Success Rate', value: '95%' },
  ];

  if (loading) {
    return (
      <div className="flex items-center justify-center min-h-screen">
        <div className="loading"></div>
      </div>
    );
  }

  return (
    <div className="min-h-screen">
      {/* Hero Section */}
      <section className="bg-gradient-to-br from-purple-600 via-blue-600 to-indigo-700 text-white">
        <div className="container py-20">
          <div className="grid grid-2 gap-12 items-center">
            <div>
              <h1 className="text-5xl font-bold mb-6 leading-tight">
                Learn Without
                <span className="block bg-gradient-to-r from-yellow-400 to-orange-400 bg-clip-text text-transparent">
                  Limits
                </span>
              </h1>
              <p className="text-xl mb-8 text-blue-100">
                Discover thousands of courses from expert instructors. 
                Build skills that matter for your career and personal growth.
              </p>
              <div className="flex flex-col sm:flex-row gap-4">
                <Link to="/courses" className="btn btn-lg bg-white text-purple-600 hover:bg-gray-100">
                  Explore Courses
                  <FiArrowRight />
                </Link>
                <Link to="/register" className="btn btn-lg btn-outline border-white text-white hover:bg-white hover:text-purple-600">
                  Start Learning Today
                </Link>
              </div>
            </div>
            
            <div className="relative">
              <div className="bg-white/10 backdrop-blur-lg rounded-2xl p-8 border border-white/20">
                <div className="grid grid-2 gap-4 mb-6">
                  {stats.map((stat, index) => (
                    <div key={index} className="text-center">
                      <stat.icon className="mx-auto mb-2 text-yellow-400" size={24} />
                      <div className="text-2xl font-bold">{stat.value}</div>
                      <div className="text-blue-200 text-sm">{stat.label}</div>
                    </div>
                  ))}
                </div>
                <div className="text-center">
                  <p className="text-blue-200">Join thousands of learners worldwide</p>
                </div>
              </div>
            </div>
          </div>
        </div>
      </section>

      {/* Categories Section */}
      <section className="py-16 bg-gray-50">
        <div className="container">
          <div className="text-center mb-12">
            <h2 className="text-3xl font-bold text-gray-900 mb-4">
              Explore Top Categories
            </h2>
            <p className="text-gray-600 max-w-2xl mx-auto">
              Choose from our most popular course categories and start your learning journey today.
            </p>
          </div>
          
          <div className="grid grid-4 gap-6">
            {categories.map((category, index) => (
              <Link
                key={index}
                to={`/courses?category=${category.category}`}
                className="group"
              >
                <div className={`bg-gradient-to-br ${category.color} rounded-xl p-6 text-white text-center transform group-hover:scale-105 transition-all duration-300 shadow-lg group-hover:shadow-xl`}>
                  <div className="text-4xl mb-4">{category.icon}</div>
                  <h3 className="text-xl font-semibold">{category.name}</h3>
                </div>
              </Link>
            ))}
          </div>
        </div>
      </section>

      {/* Featured Courses */}
      <section className="py-16">
        <div className="container">
          <div className="flex items-center justify-between mb-12">
            <div>
              <h2 className="text-3xl font-bold text-gray-900 mb-4">
                Featured Courses
              </h2>
              <p className="text-gray-600">
                Hand-picked courses from our expert instructors
              </p>
            </div>
            <Link to="/courses" className="btn btn-outline">
              View All Courses
              <FiArrowRight />
            </Link>
          </div>
          
          <div className="grid grid-3 gap-8">
            {featuredCourses.map((course) => (
              <CourseCard key={course.id} course={course} />
            ))}
          </div>
        </div>
      </section>

      {/* Popular Courses */}
      {popularCourses.length > 0 && (
        <section className="py-16 bg-gray-50">
          <div className="container">
            <div className="text-center mb-12">
              <h2 className="text-3xl font-bold text-gray-900 mb-4">
                Most Popular Courses
              </h2>
              <p className="text-gray-600">
                Join thousands of students in these trending courses
              </p>
            </div>
            
            <div className="grid grid-2 gap-8">
              {popularCourses.map((course) => (
                <CourseCard key={course.id} course={course} />
              ))}
            </div>
          </div>
        </section>
      )}

      {/* CTA Section */}
      <section className="py-20 bg-gradient-to-r from-purple-600 to-blue-600 text-white">
        <div className="container text-center">
          <h2 className="text-4xl font-bold mb-6">
            Ready to Start Learning?
          </h2>
          <p className="text-xl mb-8 text-blue-100 max-w-2xl mx-auto">
            Join our community of learners and unlock your potential with our comprehensive courses.
          </p>
          <div className="flex flex-col sm:flex-row gap-4 justify-center">
            <Link to="/register" className="btn btn-lg bg-white text-purple-600 hover:bg-gray-100">
              Get Started Free
            </Link>
            <Link to="/courses" className="btn btn-lg btn-outline border-white text-white hover:bg-white hover:text-purple-600">
              Browse Courses
            </Link>
          </div>
        </div>
      </section>
    </div>
  );
};

export default Home;