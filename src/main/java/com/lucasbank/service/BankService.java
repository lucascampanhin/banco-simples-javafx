package com.lucasbank.service;

import com.lucasbank.exception.AccountNotFoundException;
import com.lucasbank.exception.BusinessException;
import com.lucasbank.exception.InsufficientFundsException;
import com.lucasbank.model.Account;
import com.lucasbank.model.Transaction;

import java.nio.file.Path;
import java.util.*;

public class BankService {
    private final BankRepository repo;
    private final List<Account> accounts;
    private final List<Transaction> transactions;

    public BankService(Path dataDir) {
        this.repo = new BankRepository(dataDir);
        this.accounts = new ArrayList<>(repo.loadAccounts());
        this.transactions = new ArrayList<>(repo.loadTransactions());
    }

    public List<Account> listAccounts() { return Collections.unmodifiableList(accounts); }
    public List<Transaction> listTransactions() { return Collections.unmodifiableList(transactions); }

    public Account createAccount(String ownerName, String document) {
        if (ownerName == null || ownerName.isBlank() || document == null || document.isBlank()) {
            throw new BusinessException("Nome e CPF são obrigatórios");
        }
        Account a = new Account(ownerName, document);
        accounts.add(a);
        persist();
        return a;
    }

    public void deposit(String accountId, double amount) {
        Account a = find(accountId);
        if (amount <= 0) throw new BusinessException("Valor de depósito deve ser positivo");
        a.setBalance(a.getBalance() + amount);
        transactions.add(new Transaction("DEPOSIT", null, a.getId(), amount));
        persist();
    }

    public void withdraw(String accountId, double amount) {
        Account a = find(accountId);
        if (amount <= 0) throw new BusinessException("Valor de saque deve ser positivo");
        if (a.getBalance() < amount) throw new InsufficientFundsException(a.getBalance(), amount);
        a.setBalance(a.getBalance() - amount);
        transactions.add(new Transaction("WITHDRAW", a.getId(), null, amount));
        persist();
    }

    public void transfer(String fromId, String toId, double amount) {
        if (fromId.equals(toId)) throw new BusinessException("Transferência para a mesma conta não é permitida");
        Account from = find(fromId);
        Account to = find(toId);
        if (amount <= 0) throw new BusinessException("Valor de transferência deve ser positivo");
        if (from.getBalance() < amount) throw new InsufficientFundsException(from.getBalance(), amount);
        from.setBalance(from.getBalance() - amount);
        to.setBalance(to.getBalance() + amount);
        transactions.add(new Transaction("TRANSFER", from.getId(), to.getId(), amount));
        persist();
    }

    private Account find(String id) {
        return accounts.stream()
                .filter(a -> a.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new AccountNotFoundException(id));
    }

    private void persist() {
        repo.saveAccounts(accounts);
        repo.saveTransactions(transactions);
    }
}
