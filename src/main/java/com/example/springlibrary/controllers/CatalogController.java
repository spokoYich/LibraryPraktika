package com.example.springlibrary.controllers;

import com.example.springlibrary.dto.*;
import com.example.springlibrary.services.LibraryCatalogService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class CatalogController {

    private final LibraryCatalogService catalogService;

    private void checkRole(String role, String... allowedRoles) {
        if (role == null) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Не указана роль пользователя");
        }
        for (String allowed : allowedRoles) {
            if (allowed.equalsIgnoreCase(role)) {
                return;
            }
        }
        throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Недостаточно прав для этого действия");
    }

    @GetMapping("/genres")
    public List<GenreDto> getGenres() {
        return catalogService.getAllGenres();
    }

    @PostMapping("/genres")
    public GenreDto createGenre(@RequestHeader(value = "X-User-Role", defaultValue = "USER") String role,
                                @RequestBody GenreDto dto) {
        checkRole(role, "ADMIN", "MANAGER");
        return catalogService.createGenre(dto);
    }

    // --- Авторы (доступно Менеджеру и Админу) ---
    @GetMapping("/authors")
    public List<AuthorDto> getAuthors() {
        return catalogService.getAllAuthors();
    }

    @PostMapping("/authors")
    public AuthorDto createAuthor(@RequestHeader(value = "X-User-Role", defaultValue = "USER") String role,
                                  @RequestBody AuthorDto dto) {
        checkRole(role, "ADMIN", "MANAGER");
        return catalogService.createAuthor(dto);
    }

    @GetMapping("/users")
    public List<UserDto> getUsers() {
        return catalogService.getAllUsers();
    }

    @PostMapping("/users")
    public UserDto createUser(@RequestBody UserCreateDto dto) {
        return catalogService.createUser(dto);
    }

    @PatchMapping("/users/{id}/role")
    public UserDto changeUserRole(@RequestHeader(value = "X-User-Role", defaultValue = "USER") String role,
                                  @PathVariable Long id,
                                  @RequestParam String newRole) {
        checkRole(role, "ADMIN");
        return catalogService.updateUserRole(id, newRole);
    }

    @DeleteMapping("/users/{id}")
    public void deleteUser(@RequestHeader(value = "X-User-Role", defaultValue = "USER") String role,
                           @PathVariable Long id) {
        checkRole(role, "ADMIN");
        catalogService.deleteUser(id);
    }

    // --- Отзывы ---
    @GetMapping("/reviews")
    public List<ReviewDto> getReviews() {
        return catalogService.getAllReviews();
    }

    @PostMapping("/reviews")
    public ReviewDto createReview(@RequestBody ReviewDto dto) {
        return catalogService.createReview(dto);
    }
}
