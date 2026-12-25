package com.user.Service;

import org.springframework.stereotype.Service;

import com.user.dto.UserRequest;
import com.user.entity.User;
import com.user.Repository.UserRepository;

@Service
public class UserService {

    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public String register(UserRequest request) {

        if (repository.existsByUsername(request.getUsername())) {
            return "Username already exists";
        }

        if (repository.existsByEmail(request.getEmail())) {
            return "Email already exists";
        }

        User user = new User(
                request.getUsername(),
                request.getEmail(),
                request.getPassword()
        );

        repository.save(user);

        return "User registered successfully";
    }

    public String login(UserRequest request) {

        User user = repository
                .findByUsername(request.getUsername())
                .orElse(null);

        if (user == null) {
            return "Invalid username or password";
        }

        if (!user.getPassword().equals(request.getPassword())) {
            return "Invalid username or password";
        }

        return "Login successful";
    }
}