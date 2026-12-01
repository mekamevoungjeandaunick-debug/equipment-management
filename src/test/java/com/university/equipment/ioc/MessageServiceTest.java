package com.university.equipment.ioc;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MessageServiceTest {

    @Test
    void returnsMessageFromRepository() {
        MessageService service = new MessageService(new SimpleMessageRepository());

        assertEquals("Hello from the repository!", service.getMessage());
    }

    @Test
    void worksWithAnotherImplementationWithoutChangingTheService() {
        MessageRepository other = () -> "Another source";

        assertEquals("Another source", new MessageService(other).getMessage());
    }
}
