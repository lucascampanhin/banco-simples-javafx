package com.lucasbank.model;

import java.time.LocalDateTime;

public class Transaction {
    private String type; // DEPOSIT, WITHDRAW, TRANSFER
    private String fromAccountId;
    private String toAccountId;
    private double amount;
    private LocalDateTime timestamp;

    public Transaction(String type, String fromAccountId, String toAccountId, double amount) {
        this.type = type;
        this.fromAccountId = fromAccountId;
        this.toAccountId = toAccountId;
        this.amount = amount;
        this.timestamp = LocalDateTime.now();
    }

    public String getType() { return type; }
    public String getFromAccountId() { return fromAccountId; }
    public String getToAccountId() { return toAccountId; }
    public double getAmount() { return amount; }
    public LocalDateTime getTimestamp() { return timestamp; }
}
