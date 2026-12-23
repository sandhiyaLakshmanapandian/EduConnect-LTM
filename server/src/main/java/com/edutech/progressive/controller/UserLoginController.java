package com.edutech.progressive.controller;

import com.edutech.progressive.dto.LoginRequest;
import com.edutech.progressive.dto.LoginResponse;
import com.edutech.progressive.dto.UserRegistrationDTO;
import com.edutech.progressive.entity.User;
import com.edutech.progressive.jwt.JwtUtil;
import com.edutech.progressive.service.impl.UserLoginServiceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class UserLoginController {

    @Autowired
    private UserLoginServiceImpl userLoginService;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtil jwtUtil;

    // REGISTER USER
    @PostMapping("/register")
    public ResponseEntity<?> registerUser(
            @RequestBody UserRegistrationDTO registrationDTO) {

        try {

            userLoginService.registerUser(registrationDTO);

            return ResponseEntity.status(HttpStatus.CREATED)
                    .body("User registered successfully");

        } catch (Exception e) {

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }

    // LOGIN USER
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> loginUser(
            @RequestBody LoginRequest loginRequest) {

        try {

            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            loginRequest.getUsername(),
                            loginRequest.getPassword()
                    )
            );

            User user = userLoginService.getUserByUsername(
                    loginRequest.getUsername()
            );

            String token = jwtUtil.generateToken(user.getUsername());

            Integer studentId = user.getStudent() != null
                    ? user.getStudent().getStudentId()
                    : null;

            Integer teacherId = user.getTeacher() != null
                    ? user.getTeacher().getTeacherId()
                    : null;

            LoginResponse response = new LoginResponse(
                    token,
                    user.getRole(),
                    user.getUserId(),
                    studentId,
                    teacherId
            );

            return ResponseEntity.ok(response);

        } catch (AuthenticationException e) {

            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .build();
        }
    }

    // GET USER DETAILS
    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getUserDetails(
            @PathVariable int userId) {

        try {

            User user = userLoginService.getUserDetails(userId);

            if (user == null) {

                return ResponseEntity
                        .status(HttpStatus.BAD_REQUEST)
                        .body("User not found with ID: " + userId);
            }

            return ResponseEntity.ok(user);

        } catch (RuntimeException e) {

            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(e.getMessage());
        }
    }
}