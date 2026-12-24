package com.example.springlibrary.controllers;

import com.example.springlibrary.dto.BookRequestDto;
import com.example.springlibrary.dto.BookResponseDto;
import com.example.springlibrary.services.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;

    private void checkRole(String role, String... allowedRoles) {
        for (String allowed : allowedRoles) {
            if (allowed.equalsIgnoreCase(role)) {
                return;
            }
        }
        throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Недостаточно прав для этого действия");
    }

    @GetMapping
    public List<BookResponseDto> getAll() {
        return bookService.getAllBooks();
    }

    @PostMapping
    public BookResponseDto create(@RequestHeader(value = "X-User-Role", defaultValue = "USER") String role,
                                  @RequestBody BookRequestDto dto) {
        checkRole(role, "ADMIN", "MANAGER");
        return bookService.createBook(dto);
    }

    @PatchMapping("/{id}/copies")
    public BookResponseDto addCopies(@RequestHeader(value = "X-User-Role", defaultValue = "USER") String role,
                                     @PathVariable Long id,
                                     @RequestParam int delta) {
        checkRole(role, "ADMIN", "MANAGER");
        return bookService.changeCopies(id, delta);
    }

    @DeleteMapping("/{id}")
    public void delete(@RequestHeader(value = "X-User-Role", defaultValue = "USER") String role,
                       @PathVariable Long id) {
        checkRole(role, "ADMIN");
        bookService.deleteBook(id);
    }
}
