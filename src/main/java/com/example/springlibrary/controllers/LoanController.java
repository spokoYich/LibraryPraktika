package com.example.springlibrary.controllers;

import com.example.springlibrary.dto.LoanDto;
import com.example.springlibrary.services.LoanService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/loans")
@RequiredArgsConstructor
public class LoanController {

    private final LoanService loanService;

    @GetMapping
    public List<LoanDto> getAll() {
        return loanService.getAllLoans();
    }

    @PostMapping("/borrow")
    public LoanDto borrow(@RequestParam Long userId, @RequestParam Long bookId) {
        return loanService.borrowBook(userId, bookId);
    }

    @PostMapping("/{loanId}/return")
    public LoanDto returnBook(@PathVariable Long loanId) {
        return loanService.returnBook(loanId);
    }
}
