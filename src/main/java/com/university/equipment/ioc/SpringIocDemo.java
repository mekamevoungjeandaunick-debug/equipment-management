package com.university.equipment.ioc;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * With Spring: nobody writes "new MessageService(...)". The container finds
 * the annotated classes, creates the beans and injects the repository into
 * the service. This runner receives the ready-made service and uses it when
 * the application starts.
 */
@Component
public class SpringIocDemo implements CommandLineRunner {

    private final MessageService service;

    public SpringIocDemo(MessageService service) {
        this.service = service;
    }

    @Override
    public void run(String... args) {
        System.out.println("[IoC demo] " + service.getMessage());
    }
}
