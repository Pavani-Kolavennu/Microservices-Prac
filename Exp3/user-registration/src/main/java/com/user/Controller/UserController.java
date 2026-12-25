package com.user.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.user.dto.UserRequest;
import com.user.Service.UserService;

import jakarta.validation.Valid;

@RestController
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @PostMapping("/register")
    public ResponseEntity<String> register(
            @Valid @RequestBody UserRequest request) {

        String result = service.register(request);

        if (result.equals("Username already exists")
                || result.equals("Email already exists")) {

            return ResponseEntity.badRequest().body(result);
        }

        return ResponseEntity.ok(result);
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(
            @RequestBody UserRequest request) {

        String result = service.login(request);

        if (result.equals("Invalid username or password")) {
            return ResponseEntity.badRequest().body(result);
        }

        return ResponseEntity.ok(result);
    }
}