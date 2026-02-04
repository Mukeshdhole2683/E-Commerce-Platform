import axios from 'axios';

const API_BASE_URL = 'http://localhost:8080/api';

// Create axios instance
const api = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    'Content-Type': 'application/json',
  },
});

// Add token to requests if available
api.interceptors.request.use(
  (config) => {
    const token = localStorage.getItem('token');
    if (token) {
      config.headers.Authorization = `Bearer ${token}`;
    }
    return config;
  },
  (error) => {
    return Promise.reject(error);
  }
);

// Handle response errors
api.interceptors.response.use(
  (response) => response,
  (error) => {
    if (error.response?.status === 401) {
      localStorage.removeItem('token');
      localStorage.removeItem('user');
      window.location.href = '/login';
    }
    return Promise.reject(error);
  }
);

// Auth API
export const authAPI = {
  login: (credentials) => api.post('/auth/login', credentials),
  register: (userData) => api.post('/auth/register', userData),
  getProfile: () => api.get('/auth/profile'),
};

// Courses API
export const coursesAPI = {
  getPublicCourses: (params = {}) => api.get('/courses/public', { params }),
  getCourseById: (id) => api.get(`/courses/public/${id}`),
  searchCourses: (keyword) => api.get(`/courses/public/search?keyword=${keyword}`),
  getCoursesByCategory: (category) => api.get(`/courses/public/category/${category}`),
  getTopRatedCourses: () => api.get('/courses/public/top-rated'),
  getPopularCourses: () => api.get('/courses/public/popular'),
  getNewestCourses: () => api.get('/courses/public/newest'),
};

// Cart API
export const cartAPI = {
  getCart: () => api.get('/cart'),
  addToCart: (courseId) => api.post(`/cart/add/${courseId}`),
  removeFromCart: (courseId) => api.delete(`/cart/remove/${courseId}`),
  clearCart: () => api.delete('/cart/clear'),
  getCartCount: () => api.get('/cart/count'),
};

// Orders API
export const ordersAPI = {
  createOrder: () => api.post('/orders/create'),
  getOrders: () => api.get('/orders'),
  getOrderById: (id) => api.get(`/orders/${id}`),
};

// Status API
export const statusAPI = {
  getStatus: () => api.get('/status'),
};

export default api;