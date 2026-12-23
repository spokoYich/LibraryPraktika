package com.example.springlibrary.dto;

import java.util.List;

public record BookResponseDto(Long id,
                              String title,
                              Integer publicationYear,
                              Integer totalCopies,
                              Integer availableCopies,
                              String genreName,
                              List<String> authorNames) {
}
