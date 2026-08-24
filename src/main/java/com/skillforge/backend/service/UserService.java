package com.skillforge.backend.service;

import com.skillforge.backend.entity.User;
import com.skillforge.backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.Map;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    public Map<String, Object> registerUser(User user) {
        Map<String, Object> response = new HashMap<>();
        if(user.getName() == null || user.getEmail() == null || user.getPassword() == null) {
            response.put("error", "Name, email and password are required");
            return response;
        }
        if(userRepository.findByEmail(user.getEmail()) != null) {
            response.put("error", "Email already exists");
            return response;
        }
        user.setRole("USER");
        User savedUser = userRepository.save(user);
        
        response.put("message", "Registration successful");
        response.put("userId", savedUser.getId());
        response.put("name", savedUser.getName());
        response.put("email", savedUser.getEmail());
        response.put("role", savedUser.getRole());
        return response;
    }

    public Map<String, Object> loginUser(String email, String password) {
        Map<String, Object> response = new HashMap<>();
        User user = userRepository.findByEmail(email);
        if(user == null || !user.getPassword().equals(password)) {
            response.put("error", "Invalid credentials");
            return response;
        }
        response.put("message", "Login successful");
        response.put("userId", user.getId());
        response.put("name", user.getName());
        response.put("email", user.getEmail());
        response.put("role", user.getRole());
        return response;
    }
}
