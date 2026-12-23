package com.example.springlibrary.dto;

public record UserCreateDto(String email, String password, String fullName, String role) {
}
