package com.example.springlibrary.services;

import com.example.springlibrary.dto.*;
import com.example.springlibrary.entities.*;
import com.example.springlibrary.repositories.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LibraryCatalogService {

    private final GenreRepository genreRepository;
    private final AuthorRepository authorRepository;
    private final UserRepository userRepository;
    private final BookRepository bookRepository;
    private final ReviewRepository reviewRepository;

    // --- Жанры ---
    public List<GenreDto> getAllGenres() {
        return genreRepository.findAll().stream()
                .map(g -> new GenreDto(g.getId(), g.getName()))
                .toList();
    }

    public GenreDto createGenre(GenreDto dto) {
        Genre genre = new Genre();
        genre.setName(dto.name());
        Genre saved = genreRepository.save(genre);
        return new GenreDto(saved.getId(), saved.getName());
    }

    // --- Авторы ---
    public List<AuthorDto> getAllAuthors() {
        return authorRepository.findAll().stream()
                .map(a -> new AuthorDto(a.getId(), a.getFullName()))
                .toList();
    }

    public AuthorDto createAuthor(AuthorDto dto) {
        Author author = new Author();
        author.setFullName(dto.fullName());
        Author saved = authorRepository.save(author);
        return new AuthorDto(saved.getId(), saved.getFullName());
    }

    // --- Пользователи ---
    public List<UserDto> getAllUsers() {
        return userRepository.findAll().stream()
                .map(u -> new UserDto(u.getId(), u.getEmail(), u.getFullName(), u.getRole()))
                .toList();
    }

    public UserDto createUser(UserCreateDto dto) {
        User user = new User();
        user.setEmail(dto.email());
        user.setPassword(dto.password());
        user.setFullName(dto.fullName());
        user.setRole(dto.role() != null ? dto.role() : "USER");
        User saved = userRepository.save(user);
        return new UserDto(saved.getId(), saved.getEmail(), saved.getFullName(), saved.getRole());
    }

    // --- Отзывы ---
    public List<ReviewDto> getAllReviews() {
        return reviewRepository.findAll().stream()
                .map(r -> new ReviewDto(r.getId(), r.getUser().getId(), r.getBook().getId(), r.getRating(), r.getComment()))
                .toList();
    }

    public ReviewDto createReview(ReviewDto dto) {
        User user = userRepository.findById(dto.userId())
                .orElseThrow(() -> new RuntimeException("Пользователь не найден"));
        Book book = bookRepository.findById(dto.bookId())
                .orElseThrow(() -> new RuntimeException("Книга не найдена"));

        Review review = new Review();
        review.setUser(user);
        review.setBook(book);
        review.setRating(dto.rating());
        review.setComment(dto.comment());

        Review saved = reviewRepository.save(review);
        return new ReviewDto(saved.getId(), user.getId(), book.getId(), saved.getRating(), saved.getComment());
    }
}
