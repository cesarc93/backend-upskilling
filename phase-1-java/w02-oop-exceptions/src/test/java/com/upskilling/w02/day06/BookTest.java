package com.upskilling.w02.day06;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BookTest {

    @Test
    void shouldCreateAvailableBookByDefault() {
        Book book = new Book(" 978-0134685991 ", " libro1 ", "autor_a");

        assertEquals("978-0134685991", book.getIsbn());
        assertEquals("libro1", book.getTitle());
        assertEquals("autor_a", book.getAuthor());
        assertTrue(book.isAvailable());
    }

    @Test
    void shouldBorrowAndReturnBookUpdatingAvailability() {
        Book book = new Book("978-0132350884", "libro2", "autor_b");

        book.borrow();
        assertFalse(book.isAvailable());

        book.returnBook();
        assertTrue(book.isAvailable());
    }

    @Test
    void shouldThrowWhenBorrowingUnavailableOrReturningAvailableBook() {
        Book borrowedBook = new Book("978-0132350884", "libro2", "autor_b", false);
        assertThrows(IllegalStateException.class, borrowedBook::borrow);

        Book availableBook = new Book("978-0132350884", "libro2", "autor_b", true);
        assertThrows(IllegalStateException.class, availableBook::returnBook);
    }

    @Test
    void shouldCompareBooksByIsbnAndRejectBlankFields() {
        Book b1 = new Book("ISBN-1", "Titulo A", "Autor A");
        Book b2 = new Book("ISBN-1", "Titulo B", "Autor B");
        Book b3 = new Book("ISBN-2", "Titulo A", "Autor A");

        assertEquals(b1, b2);
        assertEquals(b1.hashCode(), b2.hashCode());
        assertNotEquals(b1, b3);

        assertThrows(IllegalArgumentException.class, () -> new Book("", "Titulo", "Autor"));
        assertThrows(IllegalArgumentException.class, () -> new Book("ISBN-1", "  ", "Autor"));
        assertThrows(IllegalArgumentException.class, () -> new Book("ISBN-1", "Titulo", null));
    }
}