package com.socialAuth;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
@AllArgsConstructor
public class AuthService {

    private AuthRepo repo;
    private PasswordEncoder passwordEncoder;
    private JwtUtil jwtUtil;
    private AuthenticationManager authenticationManager;

    public String register(RegisterDto user) {

        if (repo.existsByUserEmail(user.getUserEmail())) {
            throw new RuntimeException("User already exists with this email");
        }

        MyUser newUser = new MyUser();
        newUser.setUserName(user.getUserName());
        newUser.setPassword(passwordEncoder.encode(user.getPassword()));
        newUser.setUserEmail(user.getUserEmail());
        newUser.setUserRole("USER"); // keep simple

        repo.save(newUser);

        return "User Registered Successfully";
    }

    public String login(LoginDto loginDto) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginDto.getUserName(),
                        loginDto.getPassword()
                )
        );

        MyUser user = repo.findByUserName(loginDto.getUserName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        UserDetails userDetails = new org.springframework.security.core.userdetails.User(
                user.getUserName(),
                user.getPassword(),
                List.of(new SimpleGrantedAuthority("ROLE_" + user.getUserRole()))
        );
        return "Bearer " + jwtUtil.generateToken(userDetails, user.getUserRole());
    }
}