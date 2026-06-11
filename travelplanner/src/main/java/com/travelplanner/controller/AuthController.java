package com.travelplanner.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.travelplanner.dto.LoginRequest;
import com.travelplanner.model.User;
import com.travelplanner.security.JwtUtil;
import com.travelplanner.service.UserService;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin("*")
public class AuthController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public User register(
            @RequestBody User user
    ) {

        return userService.registerUser(user);
    }

    @PostMapping("/login")
    public Object login(
            @RequestBody LoginRequest loginRequest
    ) {

        User user = userService.loginUser(
                loginRequest.getEmail(),
                loginRequest.getPassword()
        );

        if(user != null) {

            String token =
                    JwtUtil.generateToken(
                            user.getEmail(),
                            user.getRole()
                    );

            Map<String, Object> response =
                    new HashMap<>();

            response.put("token", token);

            response.put("user", user);

            return response;
        }

        return "Invalid Credentials";
    }
}