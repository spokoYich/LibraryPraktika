package com.example.springlibrary.services;

import com.example.springlibrary.dto.BookRequestDto;
import com.example.springlibrary.dto.BookResponseDto;
import com.example.springlibrary.entities.Author;
import com.example.springlibrary.entities.Book;
import com.example.springlibrary.entities.Genre;
import com.example.springlibrary.repositories.AuthorRepository;
import com.example.springlibrary.repositories.BookRepository;
import com.example.springlibrary.repositories.GenreRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookService {

    private final BookRepository bookRepository;
    private final GenreRepository genreRepository;
    private final AuthorRepository authorRepository;

    public List<BookResponseDto> getAllBooks() {
        return bookRepository.findAll().stream()
                .map(this::toResponseDto)
                .toList();
    }

    @Transactional
    public BookResponseDto createBook(BookRequestDto dto) {
        Genre genre = genreRepository.findById(dto.genreId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Жанр не найден"));
        List<Author> authors = authorRepository.findAllById(dto.authorIds());

        Book book = new Book();
        book.setTitle(dto.title());
        book.setPublicationYear(dto.publicationYear());
        book.setTotalCopies(dto.totalCopies());
        book.setAvailableCopies(dto.availableCopies() != null ? dto.availableCopies() : dto.totalCopies());
        book.setGenre(genre);
        book.setAuthors(authors);

        return toResponseDto(bookRepository.save(book));
    }

    @Transactional
    public BookResponseDto changeCopies(Long id, int delta) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Книга не найдена"));

        int newTotal = (book.getTotalCopies() != null ? book.getTotalCopies() : 0) + delta;
        int newAvailable = (book.getAvailableCopies() != null ? book.getAvailableCopies() : 0) + delta;

        if (newTotal < 0 || newAvailable < 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Количество экземпляров не может стать отрицательным");
        }

        book.setTotalCopies(newTotal);
        book.setAvailableCopies(newAvailable);
        return toResponseDto(bookRepository.save(book));
    }

    @Transactional
    public void deleteBook(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Книга не найдена"));

        boolean hasActiveLoans = book.getLoans() != null && book.getLoans().stream()
                .anyMatch(loan -> loan.getReturnDate() == null);

        if (hasActiveLoans) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Нельзя удалить книгу, пока она выдана читателю");
        }

        bookRepository.delete(book);
    }

    private BookResponseDto toResponseDto(Book book) {
        String genreName = book.getGenre() != null ? book.getGenre().getName() : null;
        List<String> authorNames = book.getAuthors() != null
                ? book.getAuthors().stream().map(Author::getFullName).toList()
                : List.of();

        return new BookResponseDto(
                book.getId(),
                book.getTitle(),
                book.getPublicationYear(),
                book.getTotalCopies(),
                book.getAvailableCopies(),
                genreName,
                authorNames
        );
    }
}
