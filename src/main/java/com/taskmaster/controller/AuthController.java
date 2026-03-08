package com.taskmaster.controller;

import com.taskmaster.dto.ApiResponse;
import com.taskmaster.dto.LoginRequest;
import com.taskmaster.dto.RegisterRequest;
import com.taskmaster.model.User;
import com.taskmaster.security.JwtUtil;
import com.taskmaster.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private AuthenticationManager authenticationManager;

    // POST /api/auth/register - register a new account
    @PostMapping("/register")
    public ResponseEntity<ApiResponse> register(@RequestBody RegisterRequest request) {
        try {
            User user = userService.registerUser(request);
            // Don't return the password in the response
            user.setPassword(null);
            return ResponseEntity.ok(new ApiResponse(true, "Registration successful!", user));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(new ApiResponse(false, e.getMessage()));
        }
    }

    // POST /api/auth/login - login and get JWT token
    @PostMapping("/login")
    public ResponseEntity<ApiResponse> login(@RequestBody LoginRequest request) {
        try {
            Authentication auth = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
            );

            String token = jwtUtil.generateToken(request.getEmail());

            Map<String, String> data = new HashMap<>();
            data.put("token", token);
            data.put("type", "Bearer");

            return ResponseEntity.ok(new ApiResponse(true, "Login successful!", data));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ApiResponse(false, "Invalid email or password"));
        }
    }

    // GET /api/auth/profile - get current user's profile
    @GetMapping("/profile")
    public ResponseEntity<ApiResponse> getProfile() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userService.getUserByEmail(email);
        user.setPassword(null); // don't send password back
        return ResponseEntity.ok(new ApiResponse(true, "Profile fetched", user));
    }

    // PUT /api/auth/profile - update current user's profile
    @PutMapping("/profile")
    public ResponseEntity<ApiResponse> updateProfile(@RequestBody Map<String, String> body) {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        try {
            User updated = userService.updateProfile(email, body.get("fullName"), body.get("username"));
            updated.setPassword(null);
            return ResponseEntity.ok(new ApiResponse(true, "Profile updated", updated));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(new ApiResponse(false, e.getMessage()));
        }
    }
}
