package com.lucasbank.exception;
public class InsufficientFundsException extends BusinessException {
    public InsufficientFundsException(double balance, double amount) {
        super("Saldo insuficiente. Saldo: " + balance + ", tentativa de saque/transferência: " + amount);
    }
}
