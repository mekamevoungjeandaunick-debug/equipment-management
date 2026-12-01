package com.university.equipment.ioc;

public class SimpleMessageRepository implements MessageRepository {

    @Override
    public String getMessage() {
        return "Hello from the repository!";
    }
}
