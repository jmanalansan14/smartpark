package com.myproject.spring.smartpark.service;

import com.myproject.spring.smartpark.entity.UserAccount;
import com.myproject.spring.smartpark.exception.InvalidCredentialsException;
import com.myproject.spring.smartpark.repository.UserRepository;
import com.myproject.spring.smartpark.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public String login(String username, String password) {

        UserAccount userAccount = userRepository.findByUsername(username)
                .orElse(null);

        if (userAccount != null && passwordEncoder.matches(password, userAccount.getPassword())) {
            return jwtUtil.generateToken(username);
        }

        throw new InvalidCredentialsException("Invalid username or password");
    }

}
