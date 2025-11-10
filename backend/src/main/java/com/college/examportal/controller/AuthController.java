package com.college.examportal.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.college.examportal.entity.User;
import com.college.examportal.repo.UserRepository;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:4200")
public class AuthController {

    @Autowired
    private UserRepository repo;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User user) {
        return repo.findByEmailAndPassword(user.getEmail(), user.getPassword())
                .map(u -> ResponseEntity.ok().body(u))
                .orElse(ResponseEntity.status(401).body("Invalid Credentials"));
    }
}
