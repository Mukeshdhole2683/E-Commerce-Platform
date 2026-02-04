package com.courseplatform.controller;

import com.courseplatform.entity.CartItem;
import com.courseplatform.entity.User;
import com.courseplatform.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/cart")
@CrossOrigin(origins = "*")
@PreAuthorize("hasRole('STUDENT')")
public class CartController {
    
    @Autowired
    private CartService cartService;
    
    @PostMapping("/add/{courseId}")
    public ResponseEntity<?> addToCart(@PathVariable Long courseId, Authentication authentication) {
        try {
            User user = (User) authentication.getPrincipal();
            CartItem cartItem = cartService.addToCart(courseId, user);
            
            Map<String, Object> response = new HashMap<>();
            response.put("message", "Course added to cart successfully");
            response.put("cartItemId", cartItem.getId());
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }
    
    @DeleteMapping("/remove/{courseId}")
    public ResponseEntity<?> removeFromCart(@PathVariable Long courseId, Authentication authentication) {
        try {
            User user = (User) authentication.getPrincipal();
            cartService.removeFromCart(courseId, user);
            
            Map<String, String> response = new HashMap<>();
            response.put("message", "Course removed from cart successfully");
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }
    
    @GetMapping
    public ResponseEntity<?> getCartItems(Authentication authentication) {
        try {
            User user = (User) authentication.getPrincipal();
            List<CartItem> cartItems = cartService.getCartItems(user);
            
            Map<String, Object> response = new HashMap<>();
            response.put("cartItems", cartItems);
            response.put("totalItems", cartItems.size());
            response.put("totalAmount", cartService.getCartTotal(user));
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }
    
    @DeleteMapping("/clear")
    public ResponseEntity<?> clearCart(Authentication authentication) {
        try {
            User user = (User) authentication.getPrincipal();
            cartService.clearCart(user);
            
            Map<String, String> response = new HashMap<>();
            response.put("message", "Cart cleared successfully");
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }
    
    @GetMapping("/count")
    public ResponseEntity<?> getCartItemCount(Authentication authentication) {
        try {
            User user = (User) authentication.getPrincipal();
            long count = cartService.getCartItemCount(user);
            
            Map<String, Long> response = new HashMap<>();
            response.put("count", count);
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }
    
    @GetMapping("/total")
    public ResponseEntity<?> getCartTotal(Authentication authentication) {
        try {
            User user = (User) authentication.getPrincipal();
            BigDecimal total = cartService.getCartTotal(user);
            
            Map<String, BigDecimal> response = new HashMap<>();
            response.put("total", total);
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }
}