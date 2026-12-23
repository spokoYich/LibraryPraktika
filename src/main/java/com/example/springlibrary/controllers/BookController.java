package com.example.springlibrary.controllers;

import com.example.springlibrary.dto.BookRequestDto;
import com.example.springlibrary.dto.BookResponseDto;
import com.example.springlibrary.services.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;

    @GetMapping
    public List<BookResponseDto> getAll() {
        return bookService.getAllBooks();
    }

    @PostMapping
    public BookResponseDto create(@RequestBody BookRequestDto dto) {
        return bookService.createBook(dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        bookService.deleteBook(id);
    }
}
