package com.example.springlibrary.dto;

import java.time.LocalDate;

public record LoanDto(Long id,
                      Long userId,
                      Long bookId,
                      LocalDate loanDate,
                      LocalDate returnDate) {
}
