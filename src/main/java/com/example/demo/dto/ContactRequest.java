package com.example.demo.dto;

public record ContactRequest(
        String name,
        String email,
        String type,
        String message
) {}
