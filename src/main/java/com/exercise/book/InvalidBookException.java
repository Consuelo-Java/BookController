package com.exercise.book;


public class InvalidBookException extends RuntimeException {
    public InvalidBookException(String message) {
        super("Libro non valido :: " + message);
    }
}

