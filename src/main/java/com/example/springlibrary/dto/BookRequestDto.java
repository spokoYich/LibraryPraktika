package com.example.springlibrary.dto;

import java.util.List;

public record BookRequestDto(String title,
                             Integer publicationYear,
                             Integer totalCopies,
                             Integer availableCopies,
                             Long genreId,
                             List<Long> authorIds) {
}
