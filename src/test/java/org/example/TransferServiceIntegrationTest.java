package org.example;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest(classes =  MiniBank.class)
// 👇 TA LINIJKA JEST KLUCZOWA DLA TESTÓW ZMIENIAJĄCYCH DANE
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
class TransferServiceIntegrationTest {
    @Autowired
    TransferService transferService;
    @Autowired
    AccountStorage accountStorage;
    @Test
    void contextLoadszaduzo() {
        double przelew = 550.0;
        int id1 = 1;
        int id2 = 2;

        transferService.transfer(id1, id2, przelew);

        BankAccount account1 = accountStorage.findAccoundById(id1);
        BankAccount account2 = accountStorage.findAccoundById(id2);

        assertEquals(450.0, account1.getBalance(), 0.001);
        assertEquals(2050, account2.getBalance(), 0.001);

        transferService.transfer(id1, id2, przelew);

        BankAccount account3 = accountStorage.findAccoundById(id1);
        BankAccount account4 = accountStorage.findAccoundById(id2);

        assertEquals(450.0, account3.getBalance(), 0.001);
        assertEquals(2050, account4.getBalance(), 0.001);

    }

    @Test
    void contextLoadsprzchodzi() {
        double przelew = 550.0;
        double przelew2 = 50.0;
        int id1 = 1;
        int id2 = 2;

        transferService.transfer(id1, id2, przelew);

        BankAccount account1 = accountStorage.findAccoundById(id1);
        BankAccount account2 = accountStorage.findAccoundById(id2);

        assertEquals(450.0, account1.getBalance(), 0.001);
        assertEquals(2050, account2.getBalance(), 0.001);

        transferService.transfer(id1, id2, przelew2);

        BankAccount account3 = accountStorage.findAccoundById(id1);
        BankAccount account4 = accountStorage.findAccoundById(id2);

        assertEquals(400.0, account3.getBalance(), 0.001);
        assertEquals(2100, account4.getBalance(), 0.001);

    }
}
