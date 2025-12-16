package com.skypay.test.core;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import com.skypay.test.exception.*;
public class AccountServiceImpl implements AccountService {

    private int balance = 0;
    private final List<Transaction> transactions = new ArrayList<>();
    private final DateProvider dateProvider;

    public AccountServiceImpl(DateProvider dateProvider) {
        this.dateProvider = dateProvider;
    }

    @Override
    public void deposit(int amount) {
        validateAmount(amount);
        balance += amount;
        transactions.add(new Transaction(dateProvider.now(), amount, balance));
    }

    @Override
    public void withdraw(int amount) {
        validateAmount(amount);
        if (amount > balance) {
            throw new InsufficientBalanceException(balance , amount);
        }
        balance -= amount;
        transactions.add(new Transaction(dateProvider.now(), -amount, balance));
    }

    @Override
    public void printStatement() {
        System.out.println("Date        || Amount || Balance");

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        List<Transaction> reversed = new ArrayList<>(transactions);
        Collections.reverse(reversed);

        for (Transaction t : reversed) {
            System.out.printf(
                    "%-11s || %-6d || %d%n",
                    t.getDate().format(formatter),
                    t.getAmount(),
                    t.getBalance()
            );
        }
    }

    private void validateAmount(int amount) {
        if (amount <= 0) {
            throw new InvalidAmountException(amount);
        }
    }
}
