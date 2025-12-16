package com.skypay.test.core;

public interface AccountService {
    void deposit(int amount);
    void withdraw(int amount);
    void printStatement();
}
