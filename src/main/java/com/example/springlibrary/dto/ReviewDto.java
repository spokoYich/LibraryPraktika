package com.example.springlibrary.dto;

public record ReviewDto( Long id,
                         Long userId,
                         Long bookId,
                         Integer rating,
                         String comment) {
}
