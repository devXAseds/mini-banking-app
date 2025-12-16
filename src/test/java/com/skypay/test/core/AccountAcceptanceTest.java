package com.skypay.test.core;

import org.junit.jupiter.api.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AccountAcceptanceTest {

    private ByteArrayOutputStream output;
    private PrintStream originalOut;

    @BeforeEach
    void setUp() {
        output = new ByteArrayOutputStream();
        originalOut = System.out;
        System.setOut(new PrintStream(output));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    void should_print_bank_statement_for_given_scenario() {
        // GIVEN
        FakeDateProvider dateProvider = new FakeDateProvider();
        AccountServiceImpl account = new AccountServiceImpl(dateProvider);

        dateProvider.setDate(LocalDate.of(2012, 1, 10));
        account.deposit(1000);

        dateProvider.setDate(LocalDate.of(2012, 1, 13));
        account.deposit(2000);

        dateProvider.setDate(LocalDate.of(2012, 1, 14));
        account.withdraw(500);

        // WHEN
        account.printStatement();

        // THEN
        String expected =
                "Date || Amount || Balance\n" +
                        "14/01/2012 || -500 || 2500\n" +
                        "13/01/2012 || 2000 || 3000\n" +
                        "10/01/2012 || 1000 || 1000\n";

        assertEquals(
                normalize(expected),
                normalize(output.toString())
        );
    }

    // gonna use this to ignore spacing and identation for other examples
    private String normalize(String text) {
        return text
                .replaceAll("\\s+", "")
                .trim();
    }
}
