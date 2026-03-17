package com.myproject.spring.smartpark.service;

import com.myproject.spring.smartpark.entity.UserAccount;
import com.myproject.spring.smartpark.exception.InvalidCredentialsException;
import com.myproject.spring.smartpark.repository.UserRepository;
import com.myproject.spring.smartpark.util.JwtUtil;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.BDDMockito.given;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private JwtUtil jwtUtil;

    @InjectMocks
    private AuthService authService;

    private UserAccount userAccount;

    @BeforeEach
    void setup() {
        userAccount = new UserAccount();
        userAccount.setUsername("admin");
        userAccount.setPassword("hashedPassword123");
    }

    @Test
    void login_shouldReturnToken_whenCredentialsAreValid() {
        String username = "admin";
        String password = "password123";
        String expectedToken = "jwt.token.here";

        given(userRepository.findByUsername(username)).willReturn(Optional.of(userAccount));
        given(passwordEncoder.matches(password, userAccount.getPassword())).willReturn(true);
        given(jwtUtil.generateToken(username)).willReturn(expectedToken);

        String result = authService.login(username, password);

        assertNotNull(result);
        assertEquals(expectedToken, result);
    }

    @Test
    void login_shouldThrowException_whenUserNotFound() {
        String username = "invalidUser";
        String password = "password123";

        given(userRepository.findByUsername(username)).willReturn(Optional.empty());

        assertThrows(InvalidCredentialsException.class, () -> {
            authService.login(username, password);
        });
    }

    @Test
    void login_shouldThrowException_whenPasswordIsIncorrect() {
        String username = "admin";
        String password = "wrongPassword";

        given(userRepository.findByUsername(username)).willReturn(Optional.of(userAccount));
        given(passwordEncoder.matches(password, userAccount.getPassword())).willReturn(false);

        assertThrows(InvalidCredentialsException.class, () -> {
            authService.login(username, password);
        });
    }

    @Test
    void login_shouldThrowExceptionWithCorrectMessage() {
        String username = "admin";
        String password = "wrongPassword";

        given(userRepository.findByUsername(username)).willReturn(Optional.of(userAccount));
        given(passwordEncoder.matches(password, userAccount.getPassword())).willReturn(false);

        InvalidCredentialsException ex = assertThrows(InvalidCredentialsException.class, () -> {
            authService.login(username, password);
        });

        assertEquals("Invalid username or password", ex.getMessage());
    }

    @Test
    void login_shouldCallJwtUtilWithCorrectUsername() {
        String username = "testuser";
        String password = "testpass";
        String token = "token";

        given(userRepository.findByUsername(username)).willReturn(Optional.of(userAccount));
        given(passwordEncoder.matches(password, userAccount.getPassword())).willReturn(true);
        given(jwtUtil.generateToken(username)).willReturn(token);

        authService.login(username, password);

        assertEquals(token, authService.login(username, password));
    }
}

