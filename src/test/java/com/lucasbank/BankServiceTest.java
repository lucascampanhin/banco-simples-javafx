package com.lucasbank;

import com.lucasbank.exception.InsufficientFundsException;
import com.lucasbank.model.Account;
import com.lucasbank.service.BankService;
import org.junit.jupiter.api.Test;
import java.nio.file.Files;
import java.nio.file.Path;
import static org.junit.jupiter.api.Assertions.*;

public class BankServiceTest {

    @Test
    void deposit_withdraw_transfer_flow() throws Exception {
        Path tempDir = Files.createTempDirectory("bank-data");
        BankService svc = new BankService(tempDir);

        Account a = svc.createAccount("Alice", "111.111.111-11");
        Account b = svc.createAccount("Bob", "222.222.222-22");

        svc.deposit(a.getId(), 500);
        assertEquals(500, svc.listAccounts().stream().filter(x->x.getId().equals(a.getId())).findFirst().get().getBalance(), 0.0001);

        svc.transfer(a.getId(), b.getId(), 200);
        double balA = svc.listAccounts().stream().filter(x->x.getId().equals(a.getId())).findFirst().get().getBalance();
        double balB = svc.listAccounts().stream().filter(x->x.getId().equals(b.getId())).findFirst().get().getBalance();
        assertEquals(300, balA, 0.0001);
        assertEquals(200, balB, 0.0001);

        svc.withdraw(b.getId(), 50);
        balB = svc.listAccounts().stream().filter(x->x.getId().equals(b.getId())).findFirst().get().getBalance();
        assertEquals(150, balB, 0.0001);

        assertThrows(InsufficientFundsException.class, () -> svc.withdraw(b.getId(), 999));
    }
}
