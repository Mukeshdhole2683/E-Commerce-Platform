import React from 'react';
import { Link } from 'react-router-dom';
import { FiStar, FiClock, FiUsers } from 'react-icons/fi';

const CourseCard = ({ course }) => {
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
        <FiStar key={i} className="text-yellow-400 fill-current" size={16} />
      );
    }

    if (hasHalfStar) {
      stars.push(
        <FiStar key="half" className="text-yellow-400 fill-current opacity-50" size={16} />
      );
    }

    const emptyStars = 5 - Math.ceil(rating);
    for (let i = 0; i < emptyStars; i++) {
      stars.push(
        <FiStar key={`empty-${i}`} className="text-gray-300" size={16} />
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

  return (
    <div className="card group">
      <Link to={`/course/${course.id}`}>
        {/* Course Image */}
        <div className="relative h-48 bg-gradient-to-br from-purple-400 to-blue-500 rounded-t-lg overflow-hidden">
          {course.thumbnailUrl ? (
            <img
              src={course.thumbnailUrl}
              alt={course.title}
              className="w-full h-full object-cover group-hover:scale-105 transition-transform duration-300"
            />
          ) : (
            <div className="w-full h-full flex items-center justify-center text-white text-6xl font-bold">
              {course.title.charAt(0)}
            </div>
          )}
          
          {/* Category Badge */}
          <div className="absolute top-3 left-3">
            <span className={`px-2 py-1 rounded-full text-xs font-medium ${getCategoryColor(course.category)}`}>
              {course.category.replace('_', ' ')}
            </span>
          </div>

          {/* Discount Badge */}
          {course.discountPrice && (
            <div className="absolute top-3 right-3 bg-red-500 text-white px-2 py-1 rounded-full text-xs font-bold">
              SALE
            </div>
          )}
        </div>

        {/* Course Content */}
        <div className="p-6">
          {/* Title */}
          <h3 className="text-lg font-semibold text-gray-900 mb-2 line-clamp-2 group-hover:text-purple-600 transition-colors">
            {course.title}
          </h3>

          {/* Instructor */}
          <p className="text-sm text-gray-600 mb-3">
            By {course.instructor?.firstName} {course.instructor?.lastName}
          </p>

          {/* Description */}
          <p className="text-gray-600 text-sm mb-4 line-clamp-2">
            {course.description}
          </p>

          {/* Course Stats */}
          <div className="flex items-center justify-between text-sm text-gray-500 mb-4">
            <div className="flex items-center space-x-4">
              <div className="flex items-center space-x-1">
                <FiClock size={14} />
                <span>{course.durationInHours}h</span>
              </div>
              <div className="flex items-center space-x-1">
                <FiUsers size={14} />
                <span>{course.totalRatings || 0}</span>
              </div>
            </div>
          </div>

          {/* Rating */}
          <div className="flex items-center space-x-2 mb-4">
            <div className="flex items-center space-x-1">
              {renderStars(course.averageRating || 0)}
            </div>
            <span className="text-sm font-medium text-gray-700">
              {course.averageRating?.toFixed(1) || '0.0'}
            </span>
            <span className="text-sm text-gray-500">
              ({course.totalRatings || 0} reviews)
            </span>
          </div>

          {/* Price */}
          <div className="flex items-center justify-between">
            <div className="flex items-center space-x-2">
              {course.discountPrice ? (
                <>
                  <span className="text-2xl font-bold text-gray-900">
                    {formatPrice(course.discountPrice)}
                  </span>
                  <span className="text-lg text-gray-500 line-through">
                    {formatPrice(course.price)}
                  </span>
                </>
              ) : (
                <span className="text-2xl font-bold text-gray-900">
                  {formatPrice(course.price)}
                </span>
              )}
            </div>
          </div>
        </div>
      </Link>
    </div>
  );
};

export default CourseCard;