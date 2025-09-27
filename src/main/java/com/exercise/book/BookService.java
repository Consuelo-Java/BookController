package com.exercise.book;

import jakarta.validation.Valid;
import jakarta.validation.Validator;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class BookService {

    private final List<Book> books = new ArrayList<>();
    private final Validator validator;

    public BookService(Validator validator) {
        this.validator = validator;
    }

    public void addBook(@Valid Book book) {
        var violations = validator.validate(book);
        if (!violations.isEmpty()) {
            throw new InvalidBookException("Dati del libro non validi");
        }
        books.add(book);
    }

    public List<Book> getAllBooks() {
        return books;
    }

    public Optional<Book> getBookById(Long id) {
        return books.stream().filter(b -> b.getId().equals(id)).findFirst();
    }

    public void updateBook(Long id, @Valid Book updatedBook) {
        var violations = validator.validate(updatedBook);
        if (!violations.isEmpty()) {
            throw new InvalidBookException("Dati aggiornati non validi");
        }

        Book book = getBookById(id).orElseThrow(() -> new InvalidBookException("Libro non trovato"));
        books.remove(book);
        books.add(updatedBook);
    }

    public void deleteBook(Long id) {
        books.removeIf(b -> b.getId().equals(id));
    }

    public long countBooks() {
        return books.size();
    }

    public BigDecimal totalInventoryValue() {
        return books.stream()
                .map(Book::getPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public boolean isAvailable(Long id) {
        return getBookById(id).map(Book::getAvailable).orElse(false);
    }

    public void markAsLoaned(Long id) {
        Book book = getBookById(id).orElseThrow(() -> new InvalidBookException("Libro non trovato"));
        book.setAvailable(false);
    }

    public List<Book> filterByAvailability(boolean available) {
        return books.stream()
                .filter(b -> b.getAvailable().equals(available))
                .collect(Collectors.toList());
    }
}

