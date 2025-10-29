package com.lucasbank.service;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.lucasbank.model.Account;
import com.lucasbank.model.Transaction;

import java.io.FileReader;
import java.io.FileWriter;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class BankRepository {
    private final Path dataDir;
    private final Gson gson = new Gson();
    private final Type accountListType = new TypeToken<List<Account>>(){}.getType();
    private final Type txListType = new TypeToken<List<Transaction>>(){}.getType();

    public BankRepository(Path dataDir) {
        this.dataDir = dataDir;
        try { Files.createDirectories(dataDir); } catch (Exception ignored) {}
    }

    public List<Account> loadAccounts() {
        Path f = dataDir.resolve("accounts.json");
        if (!Files.exists(f)) return new ArrayList<>();
        try (FileReader r = new FileReader(f.toFile())) {
            List<Account> list = gson.fromJson(r, accountListType);
            return list != null ? list : new ArrayList<>();
        } catch (Exception e) { return new ArrayList<>(); }
    }

    public void saveAccounts(List<Account> accounts) {
        Path f = dataDir.resolve("accounts.json");
        try (FileWriter w = new FileWriter(f.toFile())) {
            gson.toJson(accounts, w);
        } catch (Exception ignored) {}
    }

    public List<Transaction> loadTransactions() {
        Path f = dataDir.resolve("transactions.json");
        if (!Files.exists(f)) return new ArrayList<>();
        try (FileReader r = new FileReader(f.toFile())) {
            List<Transaction> list = gson.fromJson(r, txListType);
            return list != null ? list : new ArrayList<>();
        } catch (Exception e) { return new ArrayList<>(); }
    }

    public void saveTransactions(List<Transaction> txs) {
        Path f = dataDir.resolve("transactions.json");
        try (FileWriter w = new FileWriter(f.toFile())) {
            gson.toJson(txs, w);
        } catch (Exception ignored) {}
    }
}
