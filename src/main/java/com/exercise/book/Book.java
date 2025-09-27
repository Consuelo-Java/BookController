package com.exercise.book;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public class Book {

    @NotNull(message = "ID non può essere nullo")
    private Long id;

    @NotBlank(message = "Il titolo e' obbligatorio")
    @Size(min = 2, max = 100, message = "Il titolo deve avere tra 2 e 100 caratteri")
    private String title;

    @NotBlank(message = "L'autore e' obbligatorio")
    @Size(min = 2, max = 100, message = "L'autore deve avere tra 2 e 100 caratteri")
    private String author;

    @NotBlank(message = "ISBN e' obbligatorio")
    @Pattern(regexp = "\\d{13}", message = "ISBN deve contenere 13 cifre")
    private String isbn;

    @NotNull(message = "Il prezzo e' obbligatorio")
    @DecimalMin(value = "0.0", inclusive = false, message = "Il prezzo deve essere maggiore di 0")
    private BigDecimal price;

    @NotNull(message = "La disponibilita' e' obbligatoria")
    private Boolean available;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Boolean getAvailable() {
        return available;
    }

    public void setAvailable(Boolean available) {
        this.available = available;
    }
}
