package com.skypay.test.core;
import java.time.LocalDate;

public class SystemDateProvider implements DateProvider {
    @Override
    public LocalDate now() {
        return LocalDate.now();
    }
}
