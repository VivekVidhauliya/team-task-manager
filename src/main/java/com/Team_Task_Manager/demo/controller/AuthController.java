package com.Team_Task_Manager.demo.controller;

import com.Team_Task_Manager.demo.entity.User;
import com.Team_Task_Manager.demo.repository.userRepository;
import com.Team_Task_Manager.demo.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/auth")
@CrossOrigin("*")
@RequiredArgsConstructor
public class AuthController {

    private final userRepository repo;
    private final PasswordEncoder encoder;
    private final JwtUtil jwt;

    @PostMapping("/signup")
    public String signup(@Valid @RequestBody User user) {
        user.setPassword(encoder.encode(user.getPassword()));
        repo.save(user);
        return "User registered";
    }

    @PostMapping("/login")
    public String login(@RequestBody User user) {

        User dbUser = repo.findByEmail(user.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (encoder.matches(user.getPassword(), dbUser.getPassword())) {
            return jwt.generateToken(dbUser.getEmail());
        }

        throw new RuntimeException("Invalid credentials");
    }
}