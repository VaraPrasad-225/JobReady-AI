package com.jobreadyai.jobready_backend;

public record LoginRequest(
    String email,
    String password
) {}