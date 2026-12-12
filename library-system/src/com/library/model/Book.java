package com.library.model;

import java.util.Objects;

public class Book {
    private final String isbn;
    private final String title;
    private final String author;
    private final Genre genre;
    private boolean available = true;

    public enum Genre { FICTION, SCIENCE, TECHNOLOGY, HISTORY }

    public Book(String isbn, String title, String author, Genre genre) {
        this.isbn = Objects.requireNonNull(isbn);
        this.title = Objects.requireNonNull(title);
        this.author = Objects.requireNonNull(author);
        this.genre = Objects.requireNonNull(genre);
    }

    public String getIsbn() { return isbn; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public Genre getGenre() { return genre; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }

    @Override
    public String toString() {
        return String.format("%-6s | %-28s | %-18s | %-10s | %s",
                isbn, title, author, genre, available ? "Available" : "Issued");
    }
}
