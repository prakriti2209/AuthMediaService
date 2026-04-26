package com.socialAuth;

import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/register")
@AllArgsConstructor
public class AuthController {

    private  AuthService service;

    @PostMapping
    public ResponseEntity<?> register(@RequestBody RegisterDto user ){
        this.service.register(user);
        return ResponseEntity.ok("Registered");
    }
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginDto loginDto){
        String token = service.login(loginDto);
        return ResponseEntity.ok(token);
    }
}