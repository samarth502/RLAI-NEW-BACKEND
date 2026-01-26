package com.example.ialr.Controller;//package com.example.ialr.controller;

//import com.example.ialr.dto.LoginRequest;
//import com.example.ialr.dto.LoginResponse;
//import com.example.ialr.dto.SignupRequest;
//import com.example.ialr.model.User;
//import com.example.ialr.repo.UserRepo;
import com.example.ialr.Dto.LoginRequest;
import com.example.ialr.Dto.LoginResponse;
import com.example.ialr.Dto.SignupRequest;
import com.example.ialr.Entity.User;
import com.example.ialr.Repository.UserRepo;
import com.example.ialr.config.JwtUtil;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthController(UserRepo userRepo, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    // ✅ Signup (POSTMAN only)
    @PostMapping("/signup")
    public ResponseEntity<?> signup(@Valid @RequestBody SignupRequest req) {
        if (userRepo.existsByEmailIgnoreCase(req.email)) {
            return ResponseEntity.badRequest().body(Map.of("message", "Email already exists"));
        }

        String hash = passwordEncoder.encode(req.password);
        userRepo.save(new User(req.email.toLowerCase(), hash));
        return ResponseEntity.ok(Map.of("message", "User created"));
    }

    // ✅ Login (UI will use this)
    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest req) {
        var userOpt = userRepo.findByEmailIgnoreCase(req.email);
        if (userOpt.isEmpty()) {
            return ResponseEntity.status(401).body(Map.of("message", "Invalid credentials"));
        }

        var user = userOpt.get();
        if (!passwordEncoder.matches(req.password, user.getPasswordHash())) {
            return ResponseEntity.status(401).body(Map.of("message", "Invalid credentials"));
        }

        String token = jwtUtil.generateToken(user.getEmail());
        return ResponseEntity.ok(new LoginResponse(token));
    }


    @GetMapping("/healthz")
    public String healthCheck() {
        return "OK";
    }

}
