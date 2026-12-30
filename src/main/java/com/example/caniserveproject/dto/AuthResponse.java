package com.example.caniserveproject.dto;

public record AuthResponse (
    String accessToken,
    String refreshToken
){}
