package com.lucasbank.model;

import java.util.UUID;

public class Account {
    private String id;
    private String ownerName;
    private String document; // CPF
    private double balance;

    public Account(String ownerName, String document) {
        this.id = UUID.randomUUID().toString();
        this.ownerName = ownerName;
        this.document = document;
        this.balance = 0.0;
    }

    public String getId() { return id; }
    public String getOwnerName() { return ownerName; }
    public void setOwnerName(String ownerName) { this.ownerName = ownerName; }
    public String getDocument() { return document; }
    public void setDocument(String document) { this.document = document; }
    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }
}
