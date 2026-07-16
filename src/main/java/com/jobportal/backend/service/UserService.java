package com.jobportal.backend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.jobportal.backend.model.User;
import com.jobportal.backend.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    // REGISTER
    public User registerUser(User user) {

        if (user.getName() == null || user.getName().isEmpty()) {
            user.setName("Default User");
        }

        if (user.getRole() == null || user.getRole().isEmpty()) {
            user.setRole("USER");
        }

        user.setPassword(encoder.encode(user.getPassword()));

        return userRepository.save(user);
    }

    // LOGIN
    public String loginUser(User user) {

        User existingUser = userRepository.findByEmail(user.getEmail());

        if (existingUser == null) {
            return "User not found";
        }

        if (encoder.matches(user.getPassword(), existingUser.getPassword())) {
            return "Login Successful";
        } else {
            return "Invalid Password";
        }
    }
}