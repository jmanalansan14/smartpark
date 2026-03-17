package com.myproject.spring.smartpark.filter;

import com.myproject.spring.smartpark.util.JwtUtil;
import jakarta.servlet.FilterChain;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class JwtAuthFilterTest {

    @Mock
    private JwtUtil jwtUtil;

    @Mock
    private HttpServletRequest request;

    @Mock
    private HttpServletResponse response;

    @Mock
    private FilterChain filterChain;

    @InjectMocks
    private JwtAuthFilter jwtAuthFilter;

    @BeforeEach
    void setup() {
        SecurityContextHolder.clearContext();
    }

    @Test
    void doFilterInternal_shouldExtractUsernameAndSetAuthentication() throws Exception {
        String token = "valid.jwt.token";
        String username = "testuser";
        String authHeader = "Bearer " + token;

        given(request.getHeader("Authorization")).willReturn(authHeader);
        given(jwtUtil.extractUsername(token)).willReturn(username);
        given(jwtUtil.validateToken(token)).willReturn(true);

        jwtAuthFilter.doFilterInternal(request, response, filterChain);

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        assertNotNull(authentication);
        assertEquals(username, authentication.getPrincipal());
        verify(filterChain).doFilter(request, response);
    }

    @Test
    void doFilterInternal_shouldNotSetAuthenticationWhenTokenInvalid() throws Exception {
        String token = "invalid.jwt.token";
        String authHeader = "Bearer " + token;

        given(request.getHeader("Authorization")).willReturn(authHeader);
        given(jwtUtil.extractUsername(token)).willReturn("testuser");
        given(jwtUtil.validateToken(token)).willReturn(false);

        jwtAuthFilter.doFilterInternal(request, response, filterChain);

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        assertNull(authentication);
        verify(filterChain).doFilter(request, response);
    }

    @Test
    void doFilterInternal_shouldNotSetAuthenticationWhenUsernameNull() throws Exception {
        String token = "some.token";
        String authHeader = "Bearer " + token;

        given(request.getHeader("Authorization")).willReturn(authHeader);
        given(jwtUtil.extractUsername(token)).willReturn(null);

        jwtAuthFilter.doFilterInternal(request, response, filterChain);

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        assertNull(authentication);
        verify(filterChain).doFilter(request, response);
    }

    @Test
    void doFilterInternal_shouldNotSetAuthenticationWhenAlreadyAuthenticated() throws Exception {
        String token = "valid.jwt.token";
        String username = "testuser";
        String authHeader = "Bearer " + token;

        // Set up existing authentication
        SecurityContext context = SecurityContextHolder.createEmptyContext();
        context.setAuthentication(mock(Authentication.class));
        SecurityContextHolder.setContext(context);

        given(request.getHeader("Authorization")).willReturn(authHeader);
        given(jwtUtil.extractUsername(token)).willReturn(username);
        // Note: Not stubbing validateToken since it shouldn't be called when already authenticated

        jwtAuthFilter.doFilterInternal(request, response, filterChain);

        // Authentication should remain unchanged
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        assertNotNull(authentication);
        verify(filterChain).doFilter(request, response);
        verify(jwtUtil, never()).validateToken(anyString()); // Ensure validateToken is not called
    }

    @Test
    void doFilterInternal_shouldContinueFilterChainWhenNoAuthHeader() throws Exception {
        given(request.getHeader("Authorization")).willReturn(null);

        jwtAuthFilter.doFilterInternal(request, response, filterChain);

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        assertNull(authentication);
        verify(filterChain).doFilter(request, response);
    }

    @Test
    void doFilterInternal_shouldContinueFilterChainWhenAuthHeaderNotBearer() throws Exception {
        String authHeader = "Basic dXNlcjpwYXNz";

        given(request.getHeader("Authorization")).willReturn(authHeader);

        jwtAuthFilter.doFilterInternal(request, response, filterChain);

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        assertNull(authentication);
        verify(filterChain).doFilter(request, response);
    }

    @Test
    void doFilterInternal_shouldContinueFilterChainWhenAuthHeaderTooShort() throws Exception {
        String authHeader = "Bearer";

        given(request.getHeader("Authorization")).willReturn(authHeader);

        jwtAuthFilter.doFilterInternal(request, response, filterChain);

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        assertNull(authentication);
        verify(filterChain).doFilter(request, response);
    }

    @Test
    void doFilterInternal_shouldHandleEmptyBearerToken() throws Exception {
        String authHeader = "Bearer ";

        given(request.getHeader("Authorization")).willReturn(authHeader);

        jwtAuthFilter.doFilterInternal(request, response, filterChain);

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        assertNull(authentication);
        verify(filterChain).doFilter(request, response);
    }

    @Test
    void doFilterInternal_shouldExtractTokenCorrectly() throws Exception {
        String token = "my.jwt.token";
        String authHeader = "Bearer " + token;
        String username = "testuser";

        given(request.getHeader("Authorization")).willReturn(authHeader);
        given(jwtUtil.extractUsername(token)).willReturn(username);
        given(jwtUtil.validateToken(token)).willReturn(true);

        jwtAuthFilter.doFilterInternal(request, response, filterChain);

        verify(jwtUtil).extractUsername(token);
        verify(jwtUtil).validateToken(token);
        verify(filterChain).doFilter(request, response);
    }

    @Test
    void doFilterInternal_shouldAlwaysCallFilterChain() throws Exception {
        given(request.getHeader("Authorization")).willReturn(null);

        jwtAuthFilter.doFilterInternal(request, response, filterChain);

        verify(filterChain).doFilter(request, response);
    }

    @Test
    void doFilterInternal_shouldHandleJwtUtilExceptions() throws Exception {
        String token = "malformed.token";
        String authHeader = "Bearer " + token;

        given(request.getHeader("Authorization")).willReturn(authHeader);
        given(jwtUtil.extractUsername(token)).willThrow(new RuntimeException("JWT parsing failed"));

        // The filter currently does not catch exceptions from extractUsername, so it should propagate
        assertThrows(RuntimeException.class, () -> {
            jwtAuthFilter.doFilterInternal(request, response, filterChain);
        });
    }
}
