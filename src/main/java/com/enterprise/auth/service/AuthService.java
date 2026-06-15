package com.enterprise.auth.service;

import com.enterprise.auth.model.User;
import com.enterprise.auth.repository.UserRepository;
import com.enterprise.auth.utils.JwtUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    private final   JwtUtils jwtUtils;


    public String register(String username, String password){
        if (userRepository.existsByUsername(username)){
            throw new RuntimeException("Username sudah terdaftar");
        }
        User user = User.builder()
                .username(username)
                .password(passwordEncoder.encode(password))
                .build();

        userRepository.save(user);

        return "Register berhasil";

    }

    public String login(String username, String password){
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Password salah");
        }

        return jwtUtils.generateToken(username);
    }
}
