package com.mydailymov.exception;

public final class ErrorMessages {

    private ErrorMessages() {}

    public static final String REQUIRED_FIELDS = "Email and password are required";
    public static final String INVALID_EMAIL = "Invalid email format";
    public static final String EMAIL_EXISTS = "Email already exists";
    public static final String INVALID_PASSWORD = "Password must meet complexity requirements";
    public static final String INVALID_CREDENTIALS = "Invalid credentials";
}