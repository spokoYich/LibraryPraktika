package com.example.springlibrary.controllers;

import com.example.springlibrary.dto.LoanDto;
import com.example.springlibrary.services.LoanService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/loans")
@RequiredArgsConstructor
public class LoanController {

    private final LoanService loanService;

    private void checkRole(String role, String... allowedRoles) {
        for (String allowed : allowedRoles) {
            if (allowed.equalsIgnoreCase(role)) {
                return;
            }
        }
        throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Недостаточно прав для этого действия");
    }

    @GetMapping
    public List<LoanDto> getAll() {
        return loanService.getAllLoans();
    }

    @PostMapping("/borrow")
    public LoanDto borrow(@RequestHeader(value = "X-User-Role", defaultValue = "USER") String role,
                          @RequestParam Long userId,
                          @RequestParam Long bookId) {
        checkRole(role, "ADMIN", "MANAGER");
        return loanService.borrowBook(userId, bookId);
    }

    @PostMapping("/{loanId}/return")
    public LoanDto returnBook(@RequestHeader(value = "X-User-Role", defaultValue = "USER") String role,
                              @PathVariable Long loanId) {
        checkRole(role, "ADMIN", "MANAGER");
        return loanService.returnBook(loanId);
    }
}
