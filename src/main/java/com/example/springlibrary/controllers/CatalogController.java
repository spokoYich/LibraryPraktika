package com.example.springlibrary.controllers;

import com.example.springlibrary.dto.*;
import com.example.springlibrary.services.LibraryCatalogService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class CatalogController {

    private final LibraryCatalogService catalogService;

    @GetMapping("/genres")
    public List<GenreDto> getGenres() { return catalogService.getAllGenres(); }

    @PostMapping("/genres")
    public GenreDto createGenre(@RequestBody GenreDto dto) { return catalogService.createGenre(dto); }

    @GetMapping("/authors")
    public List<AuthorDto> getAuthors() { return catalogService.getAllAuthors(); }

    @PostMapping("/authors")
    public AuthorDto createAuthor(@RequestBody AuthorDto dto) { return catalogService.createAuthor(dto); }

    @GetMapping("/users")
    public List<UserDto> getUsers() { return catalogService.getAllUsers(); }

    @PostMapping("/users")
    public UserDto createUser(@RequestBody UserCreateDto dto) { return catalogService.createUser(dto); }

    @GetMapping("/reviews")
    public List<ReviewDto> getReviews() { return catalogService.getAllReviews(); }

    @PostMapping("/reviews")
    public ReviewDto createReview(@RequestBody ReviewDto dto) { return catalogService.createReview(dto); }
}
