package com.university.equipment.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.university.equipment.exception.EquipmentNotFoundException;
import com.university.equipment.model.Category;
import com.university.equipment.model.Equipment;
import com.university.equipment.model.Status;
import com.university.equipment.repository.EquipmentRepository;

/** Minimal fake used to test the service without any real storage or GUI. */
public class FakeEquipmentRepository implements EquipmentRepository {

    private final Map<Integer, Equipment> storage = new HashMap<>();

    @Override
    public List<Equipment> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public Equipment findById(int id) {
        Equipment equipment = storage.get(id);
        if (equipment == null) {
            throw new EquipmentNotFoundException("Equipment with ID " + id + " was not found.");
        }
        return equipment;
    }

    @Override
    public void save(Equipment equipment) {
        storage.put(equipment.getId(), equipment);
    }

    @Override
    public void delete(int id) {
        storage.remove(id);
    }

    @Override
    public List<Equipment> findByStatus(Status status) {
        return storage.values().stream()
                .filter(e -> e.getStatus() == status).toList();
    }

    @Override
    public List<Equipment> findByCategory(Category category) {
        return storage.values().stream()
                .filter(e -> e.getCategory() == category).toList();
    }
}
