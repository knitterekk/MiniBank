package org.example;

import org.springframework.stereotype.Component;

@Component
public class TransferService {
    private final AccountStorage accountStorage;
    public TransferService(AccountStorage accountStorage) {
        this.accountStorage = accountStorage;
    }

    public void transfer(int fromAccount,int toAccount, double amount) {
        // Logika przelewu środków między kontami
        System.out.println("Transferring " + amount + " from " + fromAccount + " to " + toAccount);

        BankAccount from = accountStorage.findAccoundById(fromAccount);
        BankAccount to = accountStorage.findAccoundById(toAccount);
        if (from == null || to == null) {
            //throw new IllegalArgumentException
            System.out.println("One of the accounts does not exist.");
        } else if (from.getBalance() < amount) {
            //throw new IllegalArgumentException
              System.out.println("Insufficient funds in the source account.");

        } else if (amount <= 0) {
            System.out.println("Transfer amount must be positive.");

        } else{
        from.setBalance(from.getBalance() - amount);
        to.setBalance(to.getBalance() + amount);
        System.out.println("Transfer completed successfully.");
        }

        }

}

