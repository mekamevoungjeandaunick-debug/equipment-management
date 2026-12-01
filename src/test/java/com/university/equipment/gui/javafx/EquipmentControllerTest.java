package com.university.equipment.gui.javafx;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.university.equipment.model.Category;
import com.university.equipment.model.Equipment;
import com.university.equipment.model.Status;
import com.university.equipment.service.EquipmentService;
import com.university.equipment.service.FakeEquipmentRepository;

/** The controller is tested with a fake view: no window is needed. */
class EquipmentControllerTest {

    static class FakeView implements EquipmentView {
        List<Equipment> displayed;
        String lastMessage;
        String lastError;
        boolean formCleared;

        @Override public void displayEquipment(List<Equipment> equipment) { displayed = equipment; }
        @Override public void showMessage(String title, String message) { lastMessage = message; }
        @Override public void showError(String title, String message) { lastError = message; }
        @Override public void clearForm() { formCleared = true; }
    }

    private FakeView view;
    private EquipmentController controller;

    @BeforeEach
    void setUp() {
        view = new FakeView();
        controller = new EquipmentController(
                new EquipmentService(new FakeEquipmentRepository()));
        controller.setView(view);
    }

    @Test
    void addShowsNewEquipmentAndSuccessMessage() {
        controller.addEquipment("Dell", Category.COMPUTER, Status.AVAILABLE);

        assertEquals(1, view.displayed.size());
        assertEquals("Equipment added successfully.", view.lastMessage);
        assertTrue(view.formCleared);
        assertNull(view.lastError);
    }

    @Test
    void addWithBlankNameShowsErrorFromService() {
        controller.addEquipment(" ", Category.COMPUTER, Status.AVAILABLE);

        assertEquals("Equipment name is required.", view.lastError);
        assertNull(view.lastMessage);
    }

    @Test
    void deleteLoanedEquipmentShowsError() {
        controller.addEquipment("Dell", Category.COMPUTER, Status.LOANED);
        int id = view.displayed.get(0).getId();

        controller.deleteEquipment(id);

        assertEquals("Loaned equipment cannot be deleted.", view.lastError);
        assertEquals(1, view.displayed.size());
    }

    @Test
    void deleteUnknownEquipmentShowsError() {
        controller.deleteEquipment(424242);

        assertEquals("Equipment with ID 424242 was not found.", view.lastError);
    }

    @Test
    void deleteAvailableEquipmentUpdatesView() {
        controller.addEquipment("Dell", Category.COMPUTER, Status.AVAILABLE);
        int id = view.displayed.get(0).getId();

        controller.deleteEquipment(id);

        assertTrue(view.displayed.isEmpty());
        assertEquals("Equipment deleted successfully.", view.lastMessage);
    }
}
