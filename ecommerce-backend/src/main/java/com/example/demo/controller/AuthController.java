package com.example.demo.controller;

import com.example.demo.dto.LoginRequest;
import com.example.demo.dto.LoginResponse;
import com.example.demo.dto.RegisterRequest;
import com.example.demo.entity.User;
import com.example.demo.security.JwtService;
import com.example.demo.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    // ==========================
    // Register User
    // ==========================
    @PostMapping("/register")
    public ResponseEntity<String> registerUser(
            @Valid @RequestBody RegisterRequest request) {

        System.out.println("========== REGISTER API CALLED ==========");
        System.out.println("Name  : " + request.getName());
        System.out.println("Email : " + request.getEmail());

        User user = new User();

        user.setName(request.getName());
        user.setEmail(request.getEmail());

        // Raw password is passed to UserService.
        // UserServiceImpl must encode it using BCrypt before saving.
        user.setPassword(request.getPassword());

        // Default role
        user.setRole("USER");

        userService.registerUser(user);

        System.out.println("User Registered Successfully");

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body("User Registered Successfully!");
    }

    // ==========================
    // Login User
    // ==========================
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> loginUser(
            @Valid @RequestBody LoginRequest request) {

        System.out.println("========== LOGIN API CALLED ==========");
        System.out.println("Email : " + request.getEmail());

        // Authenticate user.
        // Spring Security will verify the password using BCrypt.
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

        System.out.println("Authentication Successful");

        // Generate JWT token after successful authentication.
        String jwtToken = jwtService.generateToken(
                request.getEmail()
        );

        System.out.println("JWT Token Generated");

        // Prepare login response.
        LoginResponse response = new LoginResponse();
        response.setToken(jwtToken);
        response.setMessage("Login Successful");

        System.out.println("Returning Login Response");

        return ResponseEntity.ok(response);
    }
}