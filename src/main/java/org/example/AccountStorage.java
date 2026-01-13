package org.example;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class AccountStorage {
    private List<BankAccount> bankAccounts;

    public AccountStorage() {
        this.bankAccounts = new ArrayList<>();

        bankAccounts.add(new BankAccount(1, "Alice", 1000.0));
        bankAccounts.add(new BankAccount(2, "Bob", 1500.0));
        bankAccounts.add(new BankAccount(3, "Charlie", 2000.0));

    }

    public BankAccount findAccoundById(int id) {
        for (BankAccount account : bankAccounts) {
            if (account.getId() == id) {
                return account;
            }
        }
        return null;
    }



}
