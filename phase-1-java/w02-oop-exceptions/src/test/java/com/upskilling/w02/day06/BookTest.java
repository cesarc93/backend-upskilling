package com.upskilling.w02;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BookTest {

    @Test
    void shouldCreateAvailableBookByDefault() {
        Book book = new Book(" 978-0134685991 ", " Effective Java ", " Joshua Bloch ");

        assertEquals("978-0134685991", book.getIsbn());
        assertEquals("Effective Java", book.getTitle());
        assertEquals("Joshua Bloch", book.getAuthor());
        assertTrue(book.isAvailable());
    }

    @Test
    void shouldBorrowAndReturnBookUpdatingAvailability() {
        Book book = new Book("978-0132350884", "Clean Code", "Robert C. Martin");

        book.borrow();
        assertFalse(book.isAvailable());

        book.returnBook();
        assertTrue(book.isAvailable());
    }

    @Test
    void shouldThrowWhenBorrowingUnavailableOrReturningAvailableBook() {
        Book borrowedBook = new Book("978-0132350884", "Clean Code", "Robert C. Martin", false);
        assertThrows(IllegalStateException.class, borrowedBook::borrow);

        Book availableBook = new Book("978-0132350884", "Clean Code", "Robert C. Martin", true);
        assertThrows(IllegalStateException.class, availableBook::returnBook);
    }

    @Test
    void shouldCompareBooksByIsbnAndRejectBlankFields() {
        Book b1 = new Book("ISBN-1", "Title A", "Author A");
        Book b2 = new Book("ISBN-1", "Title B", "Author B");
        Book b3 = new Book("ISBN-2", "Title A", "Author A");

        assertEquals(b1, b2);
        assertEquals(b1.hashCode(), b2.hashCode());
        assertNotEquals(b1, b3);

        assertThrows(IllegalArgumentException.class, () -> new Book("", "Title", "Author"));
        assertThrows(IllegalArgumentException.class, () -> new Book("ISBN-1", "  ", "Author"));
        assertThrows(IllegalArgumentException.class, () -> new Book("ISBN-1", "Title", null));
    }
}