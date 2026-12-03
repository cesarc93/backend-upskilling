package com.upskilling.w02.day06;

import java.util.Objects;

public class Book {

    private final String isbn;
    private String title;
    private String author;
    private boolean available;

    public Book(String isbn, String title, String author) {
        this(isbn, title, author, true);
    }

    public Book(String isbn, String title, String author, boolean available) {
        this.isbn = validateNotBlank(isbn, "ISBN must not be null or blank");
        setTitle(title);
        setAuthor(author);
        this.available = available;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = validateNotBlank(title, "Title must not be null or blank");
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = validateNotBlank(author, "Author must not be null or blank");
    }

    public boolean isAvailable() {
        return available;
    }

    public void borrow() {
        if (!available) {
            throw new IllegalStateException("Book with ISBN " + isbn + " is already borrowed");
        }
        this.available = false;
    }

    public void returnBook() {
        if (available) {
            throw new IllegalStateException("Book with ISBN " + isbn + " is already available");
        }
        this.available = true;
    }

    private String validateNotBlank(String value, String message) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(message);
        }
        return value.trim();
    }

    @Override
    public String toString() {
        return "Book{isbn='" + isbn + "', title='" + title + "', author='" + author + "', available=" + available + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Book other)) return false;
        return Objects.equals(isbn, other.isbn);
    }

    @Override
    public int hashCode() {
        return Objects.hash(isbn);
    }
}