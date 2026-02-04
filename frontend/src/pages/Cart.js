import React, { useState, useEffect } from 'react';
import { Link, useNavigate } from 'react-router-dom';
import { cartAPI, ordersAPI } from '../services/api';
import { toast } from 'react-toastify';
import { FiTrash2, FiShoppingBag, FiCreditCard, FiArrowLeft } from 'react-icons/fi';

const Cart = () => {
  const [cartItems, setCartItems] = useState([]);
  const [loading, setLoading] = useState(true);
  const [processingOrder, setProcessingOrder] = useState(false);
  const navigate = useNavigate();

  useEffect(() => {
    fetchCartItems();
  }, []);

  const fetchCartItems = async () => {
    try {
      const response = await cartAPI.getCart();
      setCartItems(response.data);
    } catch (error) {
      console.error('Error fetching cart items:', error);
      toast.error('Failed to load cart items');
    } finally {
      setLoading(false);
    }
  };

  const removeFromCart = async (courseId) => {
    try {
      await cartAPI.removeFromCart(courseId);
      setCartItems(prev => prev.filter(item => item.course.id !== courseId));
      toast.success('Course removed from cart');
    } catch (error) {
      console.error('Error removing from cart:', error);
      toast.error('Failed to remove course from cart');
    }
  };

  const clearCart = async () => {
    try {
      await cartAPI.clearCart();
      setCartItems([]);
      toast.success('Cart cleared');
    } catch (error) {
      console.error('Error clearing cart:', error);
      toast.error('Failed to clear cart');
    }
  };

  const processOrder = async () => {
    if (cartItems.length === 0) {
      toast.error('Your cart is empty');
      return;
    }

    setProcessingOrder(true);
    try {
      const response = await ordersAPI.createOrder();
      toast.success('Order placed successfully!');
      setCartItems([]);
      navigate('/dashboard', { state: { orderCreated: true } });
    } catch (error) {
      console.error('Error processing order:', error);
      const message = error.response?.data?.error || 'Failed to process order';
      toast.error(message);
    } finally {
      setProcessingOrder(false);
    }
  };

  const formatPrice = (price) => {
    return new Intl.NumberFormat('en-US', {
      style: 'currency',
      currency: 'USD',
    }).format(price);
  };

  const calculateTotal = () => {
    return cartItems.reduce((total, item) => {
      const price = item.course.discountPrice || item.course.price;
      return total + price;
    }, 0);
  };

  const calculateSavings = () => {
    return cartItems.reduce((savings, item) => {
      if (item.course.discountPrice) {
        return savings + (item.course.price - item.course.discountPrice);
      }
      return savings;
    }, 0);
  };

  if (loading) {
    return (
      <div className="flex items-center justify-center min-h-screen">
        <div className="loading"></div>
      </div>
    );
  }

  return (
    <div className="min-h-screen bg-gray-50">
      <div className="container py-8">
        {/* Header */}
        <div className="flex items-center justify-between mb-8">
          <div className="flex items-center space-x-4">
            <button
              onClick={() => navigate('/courses')}
              className="flex items-center space-x-2 text-gray-600 hover:text-gray-900"
            >
              <FiArrowLeft />
              <span>Continue Shopping</span>
            </button>
            <div className="h-6 w-px bg-gray-300"></div>
            <h1 className="text-3xl font-bold text-gray-900">Shopping Cart</h1>
          </div>
          
          {cartItems.length > 0 && (
            <button
              onClick={clearCart}
              className="text-red-600 hover:text-red-700 font-medium"
            >
              Clear Cart
            </button>
          )}
        </div>

        {cartItems.length === 0 ? (
          /* Empty Cart */
          <div className="text-center py-16">
            <FiShoppingBag className="mx-auto text-gray-400 mb-6" size={80} />
            <h2 className="text-2xl font-semibold text-gray-900 mb-4">
              Your cart is empty
            </h2>
            <p className="text-gray-600 mb-8 max-w-md mx-auto">
              Looks like you haven't added any courses to your cart yet. 
              Browse our courses and find something you'd like to learn!
            </p>
            <Link to="/courses" className="btn btn-primary btn-lg">
              Browse Courses
            </Link>
          </div>
        ) : (
          /* Cart with Items */
          <div className="grid lg:grid-cols-3 gap-8">
            {/* Cart Items */}
            <div className="lg:col-span-2">
              <div className="bg-white rounded-lg shadow-sm">
                <div className="p-6 border-b border-gray-200">
                  <h2 className="text-xl font-semibold text-gray-900">
                    {cartItems.length} Course{cartItems.length !== 1 ? 's' : ''} in Cart
                  </h2>
                </div>
                
                <div className="divide-y divide-gray-200">
                  {cartItems.map((item) => (
                    <div key={item.id} className="p-6">
                      <div className="flex items-start space-x-4">
                        {/* Course Image */}
                        <div className="flex-shrink-0">
                          <div className="w-24 h-16 bg-gradient-to-br from-purple-400 to-blue-500 rounded-lg overflow-hidden">
                            {item.course.thumbnailUrl ? (
                              <img
                                src={item.course.thumbnailUrl}
                                alt={item.course.title}
                                className="w-full h-full object-cover"
                              />
                            ) : (
                              <div className="w-full h-full flex items-center justify-center text-white font-bold">
                                {item.course.title.charAt(0)}
                              </div>
                            )}
                          </div>
                        </div>

                        {/* Course Info */}
                        <div className="flex-1 min-w-0">
                          <Link
                            to={`/course/${item.course.id}`}
                            className="text-lg font-semibold text-gray-900 hover:text-purple-600 line-clamp-2"
                          >
                            {item.course.title}
                          </Link>
                          <p className="text-sm text-gray-600 mt-1">
                            By {item.course.instructor?.firstName} {item.course.instructor?.lastName}
                          </p>
                          <div className="flex items-center space-x-4 mt-2">
                            <span className="text-sm text-gray-500">
                              {item.course.durationInHours} hours
                            </span>
                            <span className="text-sm text-gray-500">
                              {item.course.category.replace('_', ' ')}
                            </span>
                          </div>
                        </div>

                        {/* Price and Actions */}
                        <div className="flex flex-col items-end space-y-2">
                          <div className="text-right">
                            {item.course.discountPrice ? (
                              <>
                                <div className="text-lg font-bold text-gray-900">
                                  {formatPrice(item.course.discountPrice)}
                                </div>
                                <div className="text-sm text-gray-500 line-through">
                                  {formatPrice(item.course.price)}
                                </div>
                              </>
                            ) : (
                              <div className="text-lg font-bold text-gray-900">
                                {formatPrice(item.course.price)}
                              </div>
                            )}
                          </div>
                          
                          <button
                            onClick={() => removeFromCart(item.course.id)}
                            className="text-red-600 hover:text-red-700 p-2"
                            title="Remove from cart"
                          >
                            <FiTrash2 size={18} />
                          </button>
                        </div>
                      </div>
                    </div>
                  ))}
                </div>
              </div>
            </div>

            {/* Order Summary */}
            <div className="lg:col-span-1">
              <div className="bg-white rounded-lg shadow-sm p-6 sticky top-24">
                <h3 className="text-xl font-semibold text-gray-900 mb-6">Order Summary</h3>
                
                <div className="space-y-4 mb-6">
                  <div className="flex justify-between">
                    <span className="text-gray-600">Subtotal:</span>
                    <span className="font-semibold">
                      {formatPrice(cartItems.reduce((total, item) => total + item.course.price, 0))}
                    </span>
                  </div>
                  
                  {calculateSavings() > 0 && (
                    <div className="flex justify-between text-green-600">
                      <span>Discount:</span>
                      <span className="font-semibold">
                        -{formatPrice(calculateSavings())}
                      </span>
                    </div>
                  )}
                  
                  <div className="border-t pt-4">
                    <div className="flex justify-between text-lg font-bold">
                      <span>Total:</span>
                      <span>{formatPrice(calculateTotal())}</span>
                    </div>
                  </div>
                </div>

                {calculateSavings() > 0 && (
                  <div className="bg-green-50 border border-green-200 rounded-lg p-4 mb-6">
                    <p className="text-green-800 text-sm font-medium">
                      🎉 You're saving {formatPrice(calculateSavings())} on this order!
                    </p>
                  </div>
                )}

                <button
                  onClick={processOrder}
                  disabled={processingOrder}
                  className="w-full btn btn-primary btn-lg"
                >
                  {processingOrder ? (
                    <div className="flex items-center justify-center">
                      <div className="loading mr-2"></div>
                      Processing...
                    </div>
                  ) : (
                    <>
                      <FiCreditCard />
                      Checkout
                    </>
                  )}
                </button>

                <div className="mt-4 text-center">
                  <p className="text-xs text-gray-500">
                    30-Day Money-Back Guarantee
                  </p>
                </div>

                {/* Payment Methods */}
                <div className="mt-6 pt-6 border-t border-gray-200">
                  <p className="text-sm text-gray-600 mb-3">We accept:</p>
                  <div className="flex items-center space-x-2">
                    <div className="bg-gray-100 rounded px-2 py-1 text-xs font-medium">VISA</div>
                    <div className="bg-gray-100 rounded px-2 py-1 text-xs font-medium">MC</div>
                    <div className="bg-gray-100 rounded px-2 py-1 text-xs font-medium">AMEX</div>
                    <div className="bg-gray-100 rounded px-2 py-1 text-xs font-medium">PayPal</div>
                  </div>
                </div>
              </div>
            </div>
          </div>
        )}
      </div>
    </div>
  );
};

export default Cart;