package com.upskilling.w02.day06;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BankAccountTest {

    @Test
    void shouldDepositAndWithdrawWithinBalance() {
        BankAccount account = new BankAccount("ACC-100", "CLIENT1", 500.0);

        account.deposit(250.0);
        assertEquals(750.0, account.getBalance(), 0.0001);

        account.withdraw(200.0);
        assertEquals(550.0, account.getBalance(), 0.0001);
    }

    @Test
    void shouldIncrementStaticAccountCounter() {
        int before = BankAccount.getTotalAccountsCreated();
        new BankAccount("ACC-201", "CLIENT2", 100.0);
        new BankAccount("ACC-202", "CLIENT3", 0.0);

        assertTrue(BankAccount.getTotalAccountsCreated() >= before + 2);
    }

    @Test
    void shouldFormatAccountSummaryUsingStaticUtility() {
        BankAccount account = new BankAccount("ACC-300", "CLIENT4", 120.5);
        String summary = BankAccount.AccountSummary(account);

        assertTrue(summary.contains("ACC-300"));
        assertTrue(summary.contains("CLIENT4"));
        assertTrue(summary.contains("120.5"));
        assertThrows(IllegalArgumentException.class, () -> BankAccount.AccountSummary(null));
    }

    @Test
    void shouldRejectInvalidAmountsAndInsufficientFunds() {
        BankAccount account = new BankAccount("ACC-400", "CLIENT5", 100.0);

        assertThrows(IllegalArgumentException.class, () -> new BankAccount("ACC-401", "CLIENT5", -10.0));
        assertThrows(IllegalArgumentException.class, () -> account.deposit(0.0));
        assertThrows(IllegalArgumentException.class, () -> account.deposit(-50.0));
        assertThrows(IllegalArgumentException.class, () -> account.withdraw(0.0));
        assertThrows(IllegalArgumentException.class, () -> account.withdraw(-20.0));
        assertThrows(IllegalStateException.class, () -> account.withdraw(150.0));
    }
}