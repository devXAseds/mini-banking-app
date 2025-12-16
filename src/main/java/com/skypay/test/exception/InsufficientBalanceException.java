package com.skypay.test.exception;

public class InsufficientBalanceException extends RuntimeException {

    public InsufficientBalanceException(int balance, int amount) {
        super("Insufficient balance. Current balance: " + balance + ", requested: " + amount);
    }
}
