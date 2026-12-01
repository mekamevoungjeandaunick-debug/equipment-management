package com.university.equipment.gui.javafx;

import java.util.List;

import com.university.equipment.model.Equipment;

/**
 * Contract between the application controller and any view.
 * The controller does not know whether the view is JavaFX, Swing or a browser.
 */
public interface EquipmentView {

    void displayEquipment(List<Equipment> equipment);

    void showMessage(String title, String message);

    void showError(String title, String message);

    void clearForm();
}
