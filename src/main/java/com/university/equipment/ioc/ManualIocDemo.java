package com.university.equipment.ioc;

/**
 * Without Spring: this main method creates every object and connects them.
 * It is responsible for managing the dependencies.
 */
public class ManualIocDemo {

    public static void main(String[] args) {

        MessageRepository repository = new SimpleMessageRepository();

        MessageService service = new MessageService(repository);

        System.out.println(service.getMessage());
    }
}
