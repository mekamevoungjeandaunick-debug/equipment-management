package com.university.equipment.service;

import java.util.Comparator;
import java.util.List;

import com.university.equipment.model.Category;
import com.university.equipment.model.Equipment;
import com.university.equipment.model.GenericEquipment;
import com.university.equipment.model.Status;
import com.university.equipment.repository.EquipmentRepository;

import org.springframework.stereotype.Service;

/**
 * Service layer: all business rules of the application live here.
 * It knows nothing about the web, JavaFX, Swing or any other interface technology.
 *
 * Rules:
 *  1. Equipment name is mandatory.
 *  2. Names must be unique, ignoring letter case and surrounding spaces.
 *  3. Category and status are mandatory.
 *  4. Equipment must exist before deletion.
 *  5. Loaned equipment cannot be deleted.
 *  6. New equipment receives a unique ID.
 */
@Service
public class EquipmentService {

    private final EquipmentRepository repository;

    private int nextId;

    // Constructor injection: the repository comes from the outside.
    public EquipmentService(EquipmentRepository repository) {
        this.repository = repository;
        this.nextId = repository.findAll()
                .stream()
                .mapToInt(Equipment::getId)
                .max()
                .orElse(1000) + 1;
    }

    public List<Equipment> getAllEquipment() {
        return repository.findAll()
                .stream()
                .sorted(Comparator.comparingInt(Equipment::getId))
                .toList();
    }

    public void addEquipment(String name, Category category, Status status) {

        // Rule 1
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Equipment name is required.");
        }

        String normalizedName = name.trim();

        // Rule 2
        boolean duplicateExists = repository.findAll()
                .stream()
                .anyMatch(e -> e.getName().trim()
                        .equalsIgnoreCase(normalizedName));

        if (duplicateExists) {
            throw new IllegalArgumentException("Equipment name already exists.");
        }

        // Rule 3
        if (category == null) {
            throw new IllegalArgumentException("Category is required.");
        }

        if (status == null) {
            throw new IllegalArgumentException("Status is required.");
        }

        // Rule 6
        Equipment equipment = new GenericEquipment(nextId++, normalizedName, category);
        equipment.setStatus(status);

        repository.save(equipment);
    }

    public void deleteEquipment(int id) {

        // Rule 4: findById throws EquipmentNotFoundException when missing
        Equipment equipment = repository.findById(id);

        // Rule 5
        if (equipment.getStatus() == Status.LOANED) {
            throw new IllegalStateException("Loaned equipment cannot be deleted.");
        }

        repository.delete(id);
    }

    public Equipment getEquipmentById(int id) {
        // findById throws EquipmentNotFoundException when the id is unknown
        return repository.findById(id);
    }

    public List<Equipment> searchByName(String keyword) {

        String normalized = keyword == null ? "" : keyword.trim().toLowerCase();

        return getAllEquipment()
                .stream()
                .filter(e -> e.getName().toLowerCase().contains(normalized))
                .toList();
    }
}
