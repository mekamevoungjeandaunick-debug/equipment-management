package com.university.equipment.gui.javafx;

import com.university.equipment.exception.EquipmentNotFoundException;
import com.university.equipment.model.Category;
import com.university.equipment.model.Status;
import com.university.equipment.service.EquipmentService;

/**
 * Application controller: receives user actions from the view, asks the
 * service to perform them, then tells the view what to display.
 * It does not enforce business rules and does not touch the repository.
 */
public class EquipmentController {

    private final EquipmentService service;

    private EquipmentView view;

    public EquipmentController(EquipmentService service) {
        this.service = service;
    }

    // The view is created by FXMLLoader, so it is attached after construction.
    public void setView(EquipmentView view) {
        this.view = view;
    }

    public void loadEquipment() {
        view.displayEquipment(service.getAllEquipment());
    }

    public void addEquipment(String name, Category category, Status status) {
        try {
            service.addEquipment(name, category, status);
            loadEquipment();
            view.clearForm();
            view.showMessage("Success", "Equipment added successfully.");
        } catch (IllegalArgumentException | IllegalStateException ex) {
            view.showError("Unable to add equipment", ex.getMessage());
        }
    }

    public void deleteEquipment(int id) {
        try {
            service.deleteEquipment(id);
            loadEquipment();
            view.showMessage("Success", "Equipment deleted successfully.");
        } catch (IllegalArgumentException
                 | IllegalStateException
                 | EquipmentNotFoundException ex) {
            view.showError("Unable to delete equipment", ex.getMessage());
        }
    }
}
