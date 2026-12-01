package com.university.equipment.ioc;

public class MessageService {

    private final MessageRepository repository;

    public MessageService(MessageRepository repository) {
        this.repository = repository;
    }

    public String getMessage() {
        return repository.getMessage();
    }
}
