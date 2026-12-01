package com.university.equipment.ioc;

import org.springframework.stereotype.Repository;

@Repository
public class SimpleMessageRepository implements MessageRepository {

    @Override
    public String getMessage() {
        return "Hello from the repository!";
    }
}
