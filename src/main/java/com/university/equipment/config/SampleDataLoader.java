package com.university.equipment.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.university.equipment.model.Category;
import com.university.equipment.model.Status;
import com.university.equipment.service.EquipmentService;

/**
 * Replaces the manual wiring and the sample data of Main.java. Spring injects
 * the service, and the runner fills the in-memory repository at startup.
 */
@Component
public class SampleDataLoader implements CommandLineRunner {

    private final EquipmentService service;

    public SampleDataLoader(EquipmentService service) {
        this.service = service;
    }

    @Override
    public void run(String... args) {
        if (service.getAllEquipment().isEmpty()) {
            service.addEquipment("Dell Latitude", Category.COMPUTER, Status.AVAILABLE);
            service.addEquipment("Epson Projector", Category.PROJECTOR, Status.LOANED);
            service.addEquipment("HP LaserJet", Category.PRINTER, Status.BROKEN);
        }
    }
}
