package com.upskilling.w02;

import java.util.Objects;

public class BankAccount {

    private static int totalAccountsCreated = 0;

    private final String accountNumber;
    private final String ownerId;
    private double balance;

    public BankAccount(String accountNumber, String ownerId, double initialBalance) {
        this.accountNumber = validateNotBlank(accountNumber, "Account number must not be null or blank");
        this.ownerId = validateNotBlank(ownerId, "Owner id must not be null or blank");
        validatePositiveOrZero(initialBalance, "Initial balance must not be negative");
        this.balance = initialBalance;
        totalAccountsCreated++;
    }

    public static int getTotalAccountsCreated() {
        return totalAccountsCreated;
    }

    public static String formatAccountSummary(BankAccount account) {
        if (account == null) {
            throw new IllegalArgumentException("Account must not be null");
        }
        return account.accountNumber + " (owner=" + account.ownerId + ", balance=" + account.balance + ")";
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        validatePositiveAmount(amount, "Deposit amount must be greater than zero");
        this.balance += amount;
    }

    public void withdraw(double amount) {
        validatePositiveAmount(amount, "Withdrawal amount must be greater than zero");
        if (amount > this.balance) {
            throw new IllegalStateException("Insufficient funds for withdrawal");
        }
        this.balance -= amount;
    }

    private String validateNotBlank(String value, String message) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(message);
        }
        return value.trim();
    }

    private void validatePositiveAmount(double amount, String message) {
        if (Double.isNaN(amount) || Double.isInfinite(amount) || amount <= 0.0) {
            throw new IllegalArgumentException(message);
        }
    }

    private void validatePositiveOrZero(double amount, String message) {
        if (Double.isNaN(amount) || Double.isInfinite(amount) || amount < 0.0) {
            throw new IllegalArgumentException(message);
        }
    }

    @Override
    public String toString() {
        return "BankAccount{accountNumber='" + accountNumber + "', ownerId='" + ownerId + "', balance=" + balance + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof BankAccount other)) return false;
        return Objects.equals(accountNumber, other.accountNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hash(accountNumber);
    }
}