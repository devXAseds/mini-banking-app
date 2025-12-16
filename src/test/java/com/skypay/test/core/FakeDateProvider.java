package com.skypay.test.core;
import java.time.LocalDate;

class FakeDateProvider implements DateProvider {
    private LocalDate currentDate;

    void setDate(LocalDate date) {
        this.currentDate = date;
    }

    @Override
    public LocalDate now() {
        return currentDate;
    }
}