package com.lucasbank.exception;
public class AccountNotFoundException extends BusinessException {
    public AccountNotFoundException(String id) { super("Conta não encontrada: " + id); }
}
