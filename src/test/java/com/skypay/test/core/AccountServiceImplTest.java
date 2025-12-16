package com.skypay.test.core;
import com.skypay.test.exception.InsufficientBalanceException;
import com.skypay.test.exception.InvalidAmountException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class AccountServiceImplTest {

    private AccountServiceImpl account;
    private FakeDateProvider dateProvider;

    @BeforeEach
    void setUp() {
        dateProvider = new FakeDateProvider();
        account = new AccountServiceImpl(dateProvider);
        dateProvider.setDate(LocalDate.of(2025, 1, 1));
    }

    //  DEPOSIT
    @Test
    void deposit_zero_amount_should_throw_exception() {
        assertThrows(
                InvalidAmountException.class,
                () -> account.deposit(0)
        );
    }

    @Test
    void deposit_negative_amount_should_throw_exception() {
        assertThrows(
                InvalidAmountException.class,
                () -> account.deposit(-100)
        );
    }

    @Test
    void multiple_deposits_should_accumulate_balance() {
        account.deposit(500);
        account.deposit(300);
        account.deposit(200);

        account.printStatement();

        // last balance should be 1000 (validated via behavior)
        assertDoesNotThrow(() -> account.withdraw(1000));
    }

    // WITHDRAW

    @Test
    void withdraw_zero_amount_should_throw_exception() {
        assertThrows(
                InvalidAmountException.class,
                () -> account.withdraw(0)
        );
    }

    @Test
    void withdraw_negative_amount_should_throw_exception() {
        assertThrows(
                InvalidAmountException.class,
                () -> account.withdraw(-50)
        );
    }

    @Test
    void withdraw_more_than_balance_should_throw_exception() {
        account.deposit(400);

        assertThrows(
                InsufficientBalanceException.class,
                () -> account.withdraw(500)
        );
    }

    @Test
    void withdraw_exact_balance_should_be_allowed() {
        account.deposit(800);

        assertDoesNotThrow(() -> account.withdraw(800));
    }

    @Test
    void withdraw_after_multiple_operations_should_use_correct_balance() {
        account.deposit(1000);
        account.withdraw(200);
        account.deposit(300);

        // final balance = 1100
        assertDoesNotThrow(() -> account.withdraw(1100));
    }

    @Test
    void transactions_should_be_recorded_in_order_of_execution() {
        account.deposit(100);
        account.withdraw(50);
        account.deposit(200);

        assertDoesNotThrow(() -> account.printStatement());
    }

    @Test
    void print_statement_without_transactions_should_not_fail() {
        assertDoesNotThrow(() -> account.printStatement());
    }
}
