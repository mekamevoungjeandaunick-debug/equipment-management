package com.university.equipment.gui.javafx;

import com.university.equipment.gui.SampleData;
import com.university.equipment.repository.EquipmentRepository;
import com.university.equipment.repository.InMemoryEquipmentRepository;
import com.university.equipment.service.EquipmentService;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

/** Composition root: objects are created and connected by hand here. */
public class Main extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        // 1. Repository (with sample data, so the table is not empty)
        EquipmentRepository repository = new InMemoryEquipmentRepository();
        SampleData.populate(repository);

        // 2. Service, with the repository injected
        EquipmentService service = new EquipmentService(repository);

        // 3. Application controller, with the service injected
        EquipmentController controller = new EquipmentController(service);

        // 4. JavaFX view, created by FXMLLoader
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("equipment-view.fxml"));

        Scene scene = new Scene(loader.load(), 950, 650);

        EquipmentFxView view = loader.getController();

        // 5. Connect controller and view
        controller.setView(view);
        view.setController(controller);

        // 6. Display initial data
        controller.loadEquipment();

        scene.getStylesheets().add(
                getClass().getResource("equipment.css").toExternalForm());

        stage.setTitle("Equipment Management System - Refactored");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
