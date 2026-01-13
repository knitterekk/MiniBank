package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class AccountStorageTest {
    @Test
    public void testAccountStorage() {
        AccountStorage accountStorage = new AccountStorage();
        int AccountId = 1;

        boolean result = accountStorage.findAccoundById(AccountId) != null;

        assertTrue(result);
    }

    @Test
    public void testAccountStoragefalse() {
        AccountStorage accountStorage = new AccountStorage();
        int AccountId = 99;

        boolean result = accountStorage.findAccoundById(AccountId) != null;

        assertFalse(result);
    }
}
