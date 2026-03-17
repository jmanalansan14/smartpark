package com.myproject.spring.smartpark.exception;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InvalidCredentialsExceptionTest {

    @Test
    void constructor_shouldCreateExceptionWithMessage() {
        String message = "Invalid username or password";

        InvalidCredentialsException exception = new InvalidCredentialsException(message);

        assertNotNull(exception);
        assertEquals(message, exception.getMessage());
        assertNull(exception.getCause());
    }

    @Test
    void constructor_shouldHandleNullMessage() {
        InvalidCredentialsException exception = new InvalidCredentialsException(null);

        assertNotNull(exception);
        assertNull(exception.getMessage());
    }
}

