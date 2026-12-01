package com.university.equipment.gui.javafx;

import java.util.List;

import com.university.equipment.model.Category;
import com.university.equipment.model.Equipment;
import com.university.equipment.model.Status;

import javafx.beans.binding.Bindings;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

/**
 * JavaFX view (FXML controller). It only displays data and forwards user
 * actions to the application controller. It creates no equipment, does not
 * access the repository and does not validate business rules.
 */
public class EquipmentFxView implements EquipmentView {

    @FXML private TableView<Equipment> equipmentTable;
    @FXML private TableColumn<Equipment, Integer> idColumn;
    @FXML private TableColumn<Equipment, String> nameColumn;
    @FXML private TableColumn<Equipment, Category> categoryColumn;
    @FXML private TableColumn<Equipment, Status> statusColumn;

    @FXML private TextField nameField;
    @FXML private TextField searchField;
    @FXML private ComboBox<Category> categoryCombo;
    @FXML private ComboBox<Status> statusCombo;
    @FXML private Label selectedLabel;

    private final ObservableList<Equipment> masterData =
            FXCollections.observableArrayList();

    private FilteredList<Equipment> filteredData;

    // Application controller, injected by Main after the FXML is loaded.
    private EquipmentController controller;

    public void setController(EquipmentController controller) {
        this.controller = controller;
    }

    @FXML
    public void initialize() {

        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        categoryColumn.setCellValueFactory(new PropertyValueFactory<>("category"));
        statusColumn.setCellValueFactory(new PropertyValueFactory<>("status"));

        categoryCombo.setItems(
                FXCollections.observableArrayList(Category.values()));
        statusCombo.setItems(
                FXCollections.observableArrayList(Status.values()));

        categoryCombo.getSelectionModel().select(Category.COMPUTER);
        statusCombo.getSelectionModel().select(Status.AVAILABLE);

        filteredData = new FilteredList<>(masterData, equipment -> true);
        equipmentTable.setItems(filteredData);

        // Live search is a presentation operation.
        searchField.textProperty().addListener(
                (observable, oldValue, newValue) -> applySearch(newValue));

        selectedLabel.textProperty().bind(
                Bindings.createStringBinding(
                        () -> {
                            Equipment selected = equipmentTable
                                    .getSelectionModel().getSelectedItem();
                            return selected == null
                                    ? "No equipment selected"
                                    : "Selected: " + selected.getName();
                        },
                        equipmentTable.getSelectionModel().selectedItemProperty()));
    }

    private void applySearch(String keyword) {
        filteredData.setPredicate(equipment -> {
            if (keyword == null || keyword.isBlank()) {
                return true;
            }
            return equipment.getName().toLowerCase()
                    .contains(keyword.trim().toLowerCase());
        });
    }

    // Button actions: forward to the application controller.

    @FXML
    private void addEquipment() {
        if (controller == null) {
            showError("Application Error", "Controller is not initialized.");
            return;
        }

        controller.addEquipment(
                nameField.getText(),
                categoryCombo.getValue(),
                statusCombo.getValue());
    }

    @FXML
    private void deleteEquipment() {
        if (controller == null) {
            showError("Application Error", "Controller is not initialized.");
            return;
        }

        Equipment selected =
                equipmentTable.getSelectionModel().getSelectedItem();

        if (selected == null) {
            showError("Selection Required", "Select equipment before deleting.");
            return;
        }

        // The view forwards the ID; the service decides whether it is allowed.
        controller.deleteEquipment(selected.getId());
    }

    @FXML
    private void refreshEquipment() {
        if (controller != null) {
            controller.loadEquipment();
        }
        searchField.clear();
    }

    // EquipmentView implementation.

    @Override
    public void displayEquipment(List<Equipment> equipment) {
        masterData.setAll(equipment);
    }

    @Override
    public void showMessage(String title, String message) {
        show(Alert.AlertType.INFORMATION, title, message);
    }

    @Override
    public void showError(String title, String message) {
        show(Alert.AlertType.WARNING, title, message);
    }

    @Override
    public void clearForm() {
        nameField.clear();
        categoryCombo.getSelectionModel().select(Category.COMPUTER);
        statusCombo.getSelectionModel().select(Status.AVAILABLE);
    }

    private void show(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
