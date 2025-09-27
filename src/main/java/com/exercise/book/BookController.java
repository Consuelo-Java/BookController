package com.exercise.book;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {

    @Autowired
    private BookService bookService;

    @PostMapping
    public String addBook(@Valid @RequestBody Book book) {
        bookService.addBook(book);
        return "Libro aggiunto con successo";
    }

    @GetMapping
    public Page<Book> getBooks(@RequestParam(defaultValue = "0") int page,
                               @RequestParam(defaultValue = "5") int size) {
        List<Book> allBooks = bookService.getAllBooks();
        Pageable pageable = PageRequest.of(page, size);
        return new PageImpl<>(allBooks, pageable, allBooks.size());
    }

    @GetMapping("/{id}")
    public Book getBook(@PathVariable Long id) {
        return bookService.getBookById(id)
                .orElseThrow(() -> new InvalidBookException("Libro non trovato"));
    }

    @PutMapping("/{id}")
    public String updateBook(@PathVariable Long id, @Valid @RequestBody Book book) {
        bookService.updateBook(id, book);
        return "Libro aggiornato";
    }

    @DeleteMapping("/{id}")
    public String deleteBook(@PathVariable Long id) {
        bookService.deleteBook(id);
        return "Libro eliminato";
    }

    @GetMapping("/count")
    public long countBooks() {
        return bookService.countBooks();
    }

    @GetMapping("/inventory-value")
    public BigDecimal inventoryValue() {
        return bookService.totalInventoryValue();
    }

    @GetMapping("/{id}/availability")
    public boolean checkAvailability(@PathVariable Long id) {
        return bookService.isAvailable(id);
    }

    @PostMapping("/{id}/loan")
    public String loanBook(@PathVariable Long id) {
        bookService.markAsLoaned(id);
        return "Libro segnato come prestato";
    }

    @GetMapping("/filter")
    public List<Book> filterByAvailability(@RequestParam boolean available) {
        return bookService.filterByAvailability(available);
    }
}

