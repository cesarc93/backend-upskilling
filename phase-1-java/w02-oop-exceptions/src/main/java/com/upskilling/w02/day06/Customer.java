package com.upskilling.w02.day06;

import java.util.Objects;

public class Customer {

    private final String id;
    private String fullName;
    private String email;

    public Customer(String id, String fullName, String email) {
        this.id = validateId(id);
        setFullName(fullName);
        setEmail(email);
    }

    public String getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        if (fullName == null || fullName.isBlank()) {
            throw new IllegalArgumentException("Full name must not be null or blank");
        }
        this.fullName = fullName.trim();
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email == null || email.isBlank() || !email.contains("@") || !email.contains(".")) {
            throw new IllegalArgumentException("Email must be a valid non-blank address");
        }
        this.email = email.trim().toLowerCase();
    }

    private String validateId(String id) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Customer id must not be null or blank");
        }
        return id.trim();
    }

    @Override
    public String toString() {
        return "Customer{id='" + id + "', fullName='" + fullName + "', email='" + email + "'}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Customer other)) return false;// Rechaza objetos nulos o que no sean Customer; si sí lo es, lo asigna a 'other'
        return Objects.equals(id, other.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}