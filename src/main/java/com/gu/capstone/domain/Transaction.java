package com.gu.capstone.domain;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {

    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("dd/MM/yyy HH:mm:ss");

    private LocalDateTime moment;
    private double amount;  // +Crédito -Débito
    private TransactionType type;
    private String description;

    public Transaction(LocalDateTime moment, double amount, TransactionType type, String description) {
        this.moment = moment;
        this.amount = amount;
        this.type = type;
        this.description = description;
    }

    public LocalDateTime getMoment() {
        return moment;
    }

    public double getAmount() {
        return amount;
    }

    public TransactionType getType() {
        return type;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public String toString() {
        String sign = amount >= 0 ? "+" : "";
        return String.format("%s | %s | %s$.2f | %s",
                FMT.format(moment), type, sign,amount,description);
    }
}
