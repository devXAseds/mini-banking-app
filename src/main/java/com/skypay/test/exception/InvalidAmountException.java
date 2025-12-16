package com.skypay.test.exception;

public class InvalidAmountException extends RuntimeException {

    public InvalidAmountException(int amount) {
        super("Invalid amount: " + amount + ". Amount must be positive.");
    }
}
