import React, { useState, useEffect } from 'react';
import { useParams, useNavigate } from 'react-router-dom';
import { coursesAPI, cartAPI } from '../services/api';
import { useAuth } from '../context/AuthContext';
import { toast } from 'react-toastify';
import { FiStar, FiClock, FiUsers, FiPlay, FiShoppingCart, FiCheck, FiBookOpen } from 'react-icons/fi';

const CourseDetail = () => {
  const { id } = useParams();
  const navigate = useNavigate();
  const { isAuthenticated, user } = useAuth();
  const [course, setCourse] = useState(null);
  const [loading, setLoading] = useState(true);
  const [addingToCart, setAddingToCart] = useState(false);

  useEffect(() => {
    fetchCourse();
  }, [id]);

  const fetchCourse = async () => {
    try {
      const response = await coursesAPI.getCourseById(id);
      setCourse(response.data);
    } catch (error) {
      console.error('Error fetching course:', error);
      toast.error('Course not found');
      navigate('/courses');
    } finally {
      setLoading(false);
    }
  };

  const handleAddToCart = async () => {
    if (!isAuthenticated()) {
      toast.info('Please login to add courses to cart');
      navigate('/login');
      return;
    }

    setAddingToCart(true);
    try {
      await cartAPI.addToCart(course.id);
      toast.success('Course added to cart!');
    } catch (error) {
      const message = error.response?.data?.error || 'Failed to add course to cart';
      toast.error(message);
    } finally {
      setAddingToCart(false);
    }
  };

  const formatPrice = (price) => {
    return new Intl.NumberFormat('en-US', {
      style: 'currency',
      currency: 'USD',
    }).format(price);
  };

  const renderStars = (rating) => {
    const stars = [];
    const fullStars = Math.floor(rating);
    const hasHalfStar = rating % 1 !== 0;

    for (let i = 0; i < fullStars; i++) {
      stars.push(
        <FiStar key={i} className="text-yellow-400 fill-current" size={20} />
      );
    }

    if (hasHalfStar) {
      stars.push(
        <FiStar key="half" className="text-yellow-400 fill-current opacity-50" size={20} />
      );
    }

    const emptyStars = 5 - Math.ceil(rating);
    for (let i = 0; i < emptyStars; i++) {
      stars.push(
        <FiStar key={`empty-${i}`} className="text-gray-300" size={20} />
      );
    }

    return stars;
  };

  const getCategoryColor = (category) => {
    const colors = {
      PROGRAMMING: 'bg-blue-100 text-blue-800',
      DATA_SCIENCE: 'bg-green-100 text-green-800',
      DESIGN: 'bg-purple-100 text-purple-800',
      MARKETING: 'bg-orange-100 text-orange-800',
      BUSINESS: 'bg-red-100 text-red-800',
    };
    return colors[category] || 'bg-gray-100 text-gray-800';
  };

  if (loading) {
    return (
      <div className="flex items-center justify-center min-h-screen">
        <div className="loading"></div>
      </div>
    );
  }

  if (!course) {
    return (
      <div className="container py-12 text-center">
        <h2 className="text-2xl font-bold text-gray-900 mb-4">Course not found</h2>
        <button onClick={() => navigate('/courses')} className="btn btn-primary">
          Browse Courses
        </button>
      </div>
    );
  }

  return (
    <div className="min-h-screen bg-gray-50">
      {/* Hero Section */}
      <div className="bg-gradient-to-r from-purple-900 to-blue-900 text-white">
        <div className="container py-12">
          <div className="grid lg:grid-cols-3 gap-8">
            <div className="lg:col-span-2">
              {/* Breadcrumb */}
              <nav className="mb-6">
                <ol className="flex items-center space-x-2 text-sm">
                  <li>
                    <button onClick={() => navigate('/courses')} className="text-blue-200 hover:text-white">
                      Courses
                    </button>
                  </li>
                  <li className="text-blue-200">/</li>
                  <li>
                    <span className={`px-2 py-1 rounded text-xs font-medium ${getCategoryColor(course.category)}`}>
                      {course.category.replace('_', ' ')}
                    </span>
                  </li>
                </ol>
              </nav>

              {/* Course Title */}
              <h1 className="text-4xl font-bold mb-4 leading-tight">
                {course.title}
              </h1>

              {/* Course Description */}
              <p className="text-xl text-blue-100 mb-6 leading-relaxed">
                {course.description}
              </p>

              {/* Course Stats */}
              <div className="flex flex-wrap items-center gap-6 mb-6">
                <div className="flex items-center space-x-2">
                  {renderStars(course.averageRating || 0)}
                  <span className="font-semibold">
                    {course.averageRating?.toFixed(1) || '0.0'}
                  </span>
                  <span className="text-blue-200">
                    ({course.totalRatings || 0} reviews)
                  </span>
                </div>
                <div className="flex items-center space-x-2 text-blue-200">
                  <FiUsers size={18} />
                  <span>{course.totalRatings || 0} students</span>
                </div>
                <div className="flex items-center space-x-2 text-blue-200">
                  <FiClock size={18} />
                  <span>{course.durationInHours} hours</span>
                </div>
              </div>

              {/* Instructor */}
              <div className="flex items-center space-x-3">
                <div className="w-12 h-12 bg-white/20 rounded-full flex items-center justify-center">
                  <span className="text-lg font-bold">
                    {course.instructor?.firstName?.charAt(0)}
                    {course.instructor?.lastName?.charAt(0)}
                  </span>
                </div>
                <div>
                  <p className="text-sm text-blue-200">Created by</p>
                  <p className="font-semibold">
                    {course.instructor?.firstName} {course.instructor?.lastName}
                  </p>
                </div>
              </div>
            </div>

            {/* Course Card */}
            <div className="lg:col-span-1">
              <div className="bg-white rounded-lg shadow-xl p-6 sticky top-24">
                {/* Course Image */}
                <div className="relative h-48 bg-gradient-to-br from-purple-400 to-blue-500 rounded-lg mb-6 overflow-hidden">
                  {course.thumbnailUrl ? (
                    <img
                      src={course.thumbnailUrl}
                      alt={course.title}
                      className="w-full h-full object-cover"
                    />
                  ) : (
                    <div className="w-full h-full flex items-center justify-center text-white text-6xl font-bold">
                      {course.title.charAt(0)}
                    </div>
                  )}
                  <div className="absolute inset-0 bg-black/20 flex items-center justify-center">
                    <FiPlay className="text-white" size={48} />
                  </div>
                </div>

                {/* Price */}
                <div className="mb-6">
                  {course.discountPrice ? (
                    <div className="flex items-center space-x-3">
                      <span className="text-3xl font-bold text-gray-900">
                        {formatPrice(course.discountPrice)}
                      </span>
                      <span className="text-xl text-gray-500 line-through">
                        {formatPrice(course.price)}
                      </span>
                      <span className="bg-red-100 text-red-800 px-2 py-1 rounded text-sm font-medium">
                        Save {Math.round(((course.price - course.discountPrice) / course.price) * 100)}%
                      </span>
                    </div>
                  ) : (
                    <span className="text-3xl font-bold text-gray-900">
                      {formatPrice(course.price)}
                    </span>
                  )}
                </div>

                {/* Add to Cart Button */}
                <button
                  onClick={handleAddToCart}
                  disabled={addingToCart}
                  className="w-full btn btn-primary btn-lg mb-4"
                >
                  {addingToCart ? (
                    <div className="flex items-center justify-center">
                      <div className="loading mr-2"></div>
                      Adding...
                    </div>
                  ) : (
                    <>
                      <FiShoppingCart />
                      Add to Cart
                    </>
                  )}
                </button>

                {/* Course Includes */}
                <div className="border-t pt-6">
                  <h4 className="font-semibold text-gray-900 mb-4">This course includes:</h4>
                  <ul className="space-y-3 text-sm text-gray-600">
                    <li className="flex items-center space-x-3">
                      <FiPlay className="text-green-500" size={16} />
                      <span>{course.durationInHours} hours on-demand video</span>
                    </li>
                    <li className="flex items-center space-x-3">
                      <FiBookOpen className="text-green-500" size={16} />
                      <span>Downloadable resources</span>
                    </li>
                    <li className="flex items-center space-x-3">
                      <FiCheck className="text-green-500" size={16} />
                      <span>Full lifetime access</span>
                    </li>
                    <li className="flex items-center space-x-3">
                      <FiCheck className="text-green-500" size={16} />
                      <span>Access on mobile and TV</span>
                    </li>
                    <li className="flex items-center space-x-3">
                      <FiCheck className="text-green-500" size={16} />
                      <span>Certificate of completion</span>
                    </li>
                  </ul>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>

      {/* Course Content */}
      <div className="container py-12">
        <div className="grid lg:grid-cols-3 gap-8">
          <div className="lg:col-span-2">
            {/* What you'll learn */}
            <div className="bg-white rounded-lg shadow-sm p-8 mb-8">
              <h2 className="text-2xl font-bold text-gray-900 mb-6">What you'll learn</h2>
              <div className="grid md:grid-cols-2 gap-4">
                {[
                  'Master the fundamentals and advanced concepts',
                  'Build real-world projects from scratch',
                  'Learn industry best practices and standards',
                  'Get hands-on experience with practical exercises',
                  'Understand the latest tools and technologies',
                  'Develop problem-solving and critical thinking skills'
                ].map((item, index) => (
                  <div key={index} className="flex items-start space-x-3">
                    <FiCheck className="text-green-500 mt-1 flex-shrink-0" size={16} />
                    <span className="text-gray-700">{item}</span>
                  </div>
                ))}
              </div>
            </div>

            {/* Course Description */}
            <div className="bg-white rounded-lg shadow-sm p-8 mb-8">
              <h2 className="text-2xl font-bold text-gray-900 mb-6">Course Description</h2>
              <div className="prose max-w-none text-gray-700">
                <p className="mb-4">
                  {course.description}
                </p>
                <p className="mb-4">
                  This comprehensive course is designed to take you from beginner to advanced level. 
                  You'll learn through a combination of theoretical concepts and practical hands-on projects 
                  that will give you the confidence to apply your new skills in real-world scenarios.
                </p>
                <p>
                  Whether you're looking to advance your career, start a new one, or simply expand your 
                  knowledge, this course provides the perfect foundation to achieve your goals.
                </p>
              </div>
            </div>

            {/* Requirements */}
            <div className="bg-white rounded-lg shadow-sm p-8 mb-8">
              <h2 className="text-2xl font-bold text-gray-900 mb-6">Requirements</h2>
              <ul className="space-y-2 text-gray-700">
                <li>• No prior experience required - we'll teach you everything you need to know</li>
                <li>• A computer with internet access</li>
                <li>• Willingness to learn and practice</li>
                <li>• Basic computer skills (file management, web browsing)</li>
              </ul>
            </div>

            {/* Who this course is for */}
            <div className="bg-white rounded-lg shadow-sm p-8">
              <h2 className="text-2xl font-bold text-gray-900 mb-6">Who this course is for</h2>
              <ul className="space-y-2 text-gray-700">
                <li>• Beginners who want to learn from scratch</li>
                <li>• Professionals looking to upgrade their skills</li>
                <li>• Students seeking practical knowledge</li>
                <li>• Anyone interested in {course.category.toLowerCase().replace('_', ' ')}</li>
              </ul>
            </div>
          </div>

          {/* Sidebar */}
          <div className="lg:col-span-1">
            {/* Instructor Info */}
            <div className="bg-white rounded-lg shadow-sm p-6 mb-6">
              <h3 className="text-lg font-semibold text-gray-900 mb-4">Instructor</h3>
              <div className="flex items-center space-x-4 mb-4">
                <div className="w-16 h-16 bg-gradient-to-r from-purple-400 to-blue-500 rounded-full flex items-center justify-center text-white text-xl font-bold">
                  {course.instructor?.firstName?.charAt(0)}
                  {course.instructor?.lastName?.charAt(0)}
                </div>
                <div>
                  <h4 className="font-semibold text-gray-900">
                    {course.instructor?.firstName} {course.instructor?.lastName}
                  </h4>
                  <p className="text-gray-600 text-sm">Expert Instructor</p>
                </div>
              </div>
              <p className="text-gray-700 text-sm">
                Experienced professional with years of industry expertise, 
                passionate about sharing knowledge and helping students succeed.
              </p>
            </div>

            {/* Course Stats */}
            <div className="bg-white rounded-lg shadow-sm p-6">
              <h3 className="text-lg font-semibold text-gray-900 mb-4">Course Stats</h3>
              <div className="space-y-4">
                <div className="flex justify-between">
                  <span className="text-gray-600">Students Enrolled</span>
                  <span className="font-semibold">{course.totalRatings || 0}</span>
                </div>
                <div className="flex justify-between">
                  <span className="text-gray-600">Duration</span>
                  <span className="font-semibold">{course.durationInHours} hours</span>
                </div>
                <div className="flex justify-between">
                  <span className="text-gray-600">Category</span>
                  <span className="font-semibold">{course.category.replace('_', ' ')}</span>
                </div>
                <div className="flex justify-between">
                  <span className="text-gray-600">Level</span>
                  <span className="font-semibold">All Levels</span>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
  );
};

export default CourseDetail;