package com.tcs.challenge.client.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ClientTest {

    @Test
    void shouldCreateClientWithAllFields() {
        Client client = new Client();
        client.setClientId("CLIENT001");
        client.setName("Jose Lema");
        client.setGender(Gender.MALE);
        client.setAge(30);
        client.setIdentification("1234567890");
        client.setAddress("Otavalo sn y principal");
        client.setPhone("098254785");
        client.setPassword("1234");
        client.setStatus(true);

        assertNotNull(client);
        assertEquals("CLIENT001", client.getClientId());
        assertEquals("Jose Lema", client.getName());
        assertEquals(Gender.MALE, client.getGender());
        assertEquals(30, client.getAge());
        assertEquals("1234567890", client.getIdentification());
        assertEquals("Otavalo sn y principal", client.getAddress());
        assertEquals("098254785", client.getPhone());
        assertEquals("1234", client.getPassword());
        assertTrue(client.getStatus());
    }

    @Test
    void shouldInheritPersonFields() {
        Client client = new Client();
        client.setName("Marianela Montalvo");
        client.setGender(Gender.FEMALE);
        client.setAge(28);
        client.setIdentification("0987654321");

        Person person = client;
        assertEquals("Marianela Montalvo", person.getName());
        assertEquals(Gender.FEMALE, person.getGender());
        assertEquals(28, person.getAge());
        assertEquals("0987654321", person.getIdentification());
    }

    @Test
    void shouldEqualByReference() {
        Client client1 = new Client();
        client1.setClientId("CLIENT001");

        Client client2 = new Client();
        client2.setClientId("CLIENT001");

        assertNotSame(client1, client2);
    }

    @Test
    void shouldHandleDefaultValues() {
        Client client = new Client();
        assertNull(client.getClientId());
        assertNull(client.getName());
        assertNull(client.getStatus());
    }

}
