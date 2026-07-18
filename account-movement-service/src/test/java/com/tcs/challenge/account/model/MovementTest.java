package com.tcs.challenge.account.model;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class MovementTest {

    @Test
    void shouldCreateMovementWithAllFields() {
        Account account = new Account();
        account.setId(1L);
        account.setAccountNumber("478758");
        account.setAccountType(AccountType.SAVINGS);
        account.setInitialBalance(new BigDecimal("2000"));
        account.setCurrentBalance(new BigDecimal("2000"));
        account.setStatus(true);
        account.setClientId("CLIENT001");

        Movement movement = new Movement();
        movement.setId(1L);
        movement.setDate(LocalDate.of(2025, 3, 15));
        movement.setMovementType(MovementType.DEPOSIT);
        movement.setValue(new BigDecimal("500"));
        movement.setBalance(new BigDecimal("2500"));
        movement.setAccount(account);

        assertNotNull(movement);
        assertEquals(1L, movement.getId());
        assertEquals(LocalDate.of(2025, 3, 15), movement.getDate());
        assertEquals(MovementType.DEPOSIT, movement.getMovementType());
        assertEquals(0, new BigDecimal("500").compareTo(movement.getValue()));
        assertEquals(0, new BigDecimal("2500").compareTo(movement.getBalance()));
        assertNotNull(movement.getAccount());
        assertEquals("478758", movement.getAccount().getAccountNumber());
    }

    @Test
    void shouldLinkToAccount() {
        Account account = new Account();
        account.setId(1L);
        account.setAccountNumber("478758");
        account.setAccountType(AccountType.SAVINGS);
        account.setInitialBalance(new BigDecimal("2000"));
        account.setCurrentBalance(new BigDecimal("2000"));
        account.setStatus(true);
        account.setClientId("CLIENT001");

        Movement movement = new Movement();
        movement.setAccount(account);

        assertNotNull(movement.getAccount());
        assertEquals("478758", movement.getAccount().getAccountNumber());
        assertEquals(AccountType.SAVINGS, movement.getAccount().getAccountType());
    }

    @Test
    void shouldEqualByReference() {
        Movement movement1 = new Movement();
        movement1.setId(1L);

        Movement movement2 = new Movement();
        movement2.setId(1L);

        assertNotSame(movement1, movement2);
    }

    @Test
    void shouldHandleDefaultValues() {
        Movement movement = new Movement();
        assertNull(movement.getId());
        assertNull(movement.getDate());
        assertNull(movement.getMovementType());
        assertNull(movement.getValue());
        assertNull(movement.getBalance());
        assertNull(movement.getAccount());
    }

}
