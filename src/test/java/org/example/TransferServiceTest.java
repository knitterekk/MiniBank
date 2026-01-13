package org.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TransferServiceTest {
    @Mock
    private AccountStorage bankAccountStorage;

    @InjectMocks
    private TransferService transferServiceTest;

    @Test
    void transferwszystkogit() {
        int fromAccountId = 1;
        int toAccountId = 2;
        double amount = 100.0;

        BankAccount fromAccount = new BankAccount(fromAccountId, "Alice", 500.0);
        when(bankAccountStorage.findAccoundById(fromAccountId)).thenReturn(fromAccount);
        BankAccount toAccount = new BankAccount(toAccountId, "Bob", 300.0);
        when(bankAccountStorage.findAccoundById(toAccountId)).thenReturn(toAccount);

        transferServiceTest.transfer(fromAccountId,toAccountId, amount);

       assertEquals(400.0, fromAccount.getBalance());
       assertEquals(400.0, toAccount.getBalance());
    }

    @Test
    void transferzaduzakwota() {
        int fromAccountId = 1;
        int toAccountId = 2;
        double amount = 9000.0;

        BankAccount fromAccount = new BankAccount(fromAccountId, "Alice", 500.0);
        when(bankAccountStorage.findAccoundById(fromAccountId)).thenReturn(fromAccount);
        BankAccount toAccount = new BankAccount(toAccountId, "Bob", 300.0);
        when(bankAccountStorage.findAccoundById(toAccountId)).thenReturn(toAccount);

        transferServiceTest.transfer(fromAccountId,toAccountId, amount);

        assertEquals(500.0, fromAccount.getBalance());
        assertEquals(300.0, toAccount.getBalance());
    }

    @Test
    void transfertoAbrak() {
        int fromAccountId = 1;
        int toAccountId = 3;
        double amount = 100.0;

        BankAccount fromAccount = new BankAccount(fromAccountId, "Alice", 500.0);
        when(bankAccountStorage.findAccoundById(fromAccountId)).thenReturn(fromAccount);
        BankAccount toAccount = new BankAccount(toAccountId, "Bob", 300.0);
        when(bankAccountStorage.findAccoundById(toAccountId)).thenReturn(null);

        transferServiceTest.transfer(fromAccountId,toAccountId, amount);

        assertEquals(500.0, fromAccount.getBalance());
        assertEquals(300.0, toAccount.getBalance());
    }

    @Test
    void transferfromAbrak() {
        int fromAccountId = 3;
        int toAccountId = 2;
        double amount = 100.0;

        BankAccount fromAccount = new BankAccount(fromAccountId, "Alice", 500.0);
        when(bankAccountStorage.findAccoundById(fromAccountId)).thenReturn(null);
        BankAccount toAccount = new BankAccount(toAccountId, "Bob", 300.0);
        when(bankAccountStorage.findAccoundById(toAccountId)).thenReturn(toAccount);

        transferServiceTest.transfer(fromAccountId,toAccountId, amount);

        assertEquals(500.0, fromAccount.getBalance());
        assertEquals(300.0, toAccount.getBalance());
    }

    @Test
    void transferminusowakwotaa() {
        int fromAccountId = 1;
        int toAccountId = 2;
        double amount = -100.0;

        BankAccount fromAccount = new BankAccount(fromAccountId, "Alice", 500.0);
        when(bankAccountStorage.findAccoundById(fromAccountId)).thenReturn(fromAccount);
        BankAccount toAccount = new BankAccount(toAccountId, "Bob", 300.0);
        when(bankAccountStorage.findAccoundById(toAccountId)).thenReturn(toAccount);

        transferServiceTest.transfer(fromAccountId,toAccountId, amount);

        assertEquals(500.0, fromAccount.getBalance());
        assertEquals(300.0, toAccount.getBalance());
    }
}
