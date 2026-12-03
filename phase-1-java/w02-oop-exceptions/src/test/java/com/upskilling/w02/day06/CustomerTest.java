package com.upskilling.w02.day06;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CustomerTest {

    @Test
    void shouldCreateCustomerAndFields() {
        Customer customer = new Customer("  A01 ", "  Ana Torres  ", "  ANA.TORRES@Example.com  ");

        assertEquals("A01", customer.getId());
        assertEquals("Ana Torres", customer.getFullName());
        assertEquals("ana.torres@example.com", customer.getEmail());
    }

    @Test
    void shouldUpdateMutableFieldsWithValidation() {
        Customer customer = new Customer("A02", "Luis Perez", "luis@example.com");

        customer.setFullName("  Luis Alberto Perez ");
        customer.setEmail("LUIS.PEREZ@Example.org");

        assertEquals("Luis Alberto Perez", customer.getFullName());
        assertEquals("luis.perez@example.org", customer.getEmail());
    }

    @Test
    void shouldCompareCustomersByIdForEquality() {
        Customer first = new Customer("A03", "Sofia Ruiz", "sofia@example.com");
        Customer sameIdDifferentName = new Customer("A03", "Sofia Gomez", "other@example.com");
        Customer differentId = new Customer("A04", "Sofia Ruiz", "sofia@example.com");

        assertEquals(first, sameIdDifferentName);
        assertEquals(first.hashCode(), sameIdDifferentName.hashCode());
        assertNotEquals(first, differentId);
    }

    @Test
    void shouldRejectInvalidCustomerInputs() {
        assertThrows(IllegalArgumentException.class, () -> new Customer(" ", "Ana", "ana@example.com"));
        assertThrows(IllegalArgumentException.class, () -> new Customer(null, "Ana", "ana@example.com"));
        assertThrows(IllegalArgumentException.class, () -> new Customer("A1", "", "ana@example.com"));
        assertThrows(IllegalArgumentException.class, () -> new Customer("A1", "Ana", "invalid-email"));
        assertThrows(IllegalArgumentException.class, () -> new Customer("A1", "Ana", " "));

        Customer customer = new Customer("A01", "Ana", "ana@example.com");
        assertThrows(IllegalArgumentException.class, () -> customer.setFullName("   "));
        assertThrows(IllegalArgumentException.class, () -> customer.setEmail("sin-arroba"));
    }
}