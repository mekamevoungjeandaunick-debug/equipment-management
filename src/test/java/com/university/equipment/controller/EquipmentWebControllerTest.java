package com.university.equipment.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.ConcurrentModel;
import org.springframework.ui.Model;

import com.university.equipment.exception.EquipmentNotFoundException;
import com.university.equipment.model.Category;
import com.university.equipment.model.Status;
import com.university.equipment.service.EquipmentService;
import com.university.equipment.service.FakeEquipmentRepository;

/** Plain unit tests: the controllers are called directly, no server needed. */
class EquipmentWebControllerTest {

    private EquipmentService service;
    private EquipmentWebController controller;

    @BeforeEach
    void setUp() {
        service = new EquipmentService(new FakeEquipmentRepository());
        service.addEquipment("Dell Latitude", Category.COMPUTER, Status.AVAILABLE);
        service.addEquipment("Epson Projector", Category.PROJECTOR, Status.LOANED);
        controller = new EquipmentWebController(service);
    }

    @Test
    void helloReturnsGreeting() {
        assertEquals("Hello, Spring Boot!", controller.hello());
    }

    @Test
    void listReturnsOneLinePerEquipment() {
        String text = controller.listEquipment(null);

        assertEquals(
                "1001 - Dell Latitude - COMPUTER - AVAILABLE\n"
                        + "1002 - Epson Projector - PROJECTOR - LOANED",
                text);
    }

    @Test
    void listWithNameParameterFilters() {
        assertEquals("1002 - Epson Projector - PROJECTOR - LOANED",
                controller.listEquipment("EPSON"));
    }

    @Test
    void searchReportsWhenNothingMatches() {
        assertEquals("No equipment found.", controller.searchEquipment("zzz"));
    }

    @Test
    void getByIdShowsDetails() {
        String text = controller.getEquipmentById(1001);

        assertTrue(text.contains("ID: 1001"));
        assertTrue(text.contains("Name: Dell Latitude"));
        assertTrue(text.contains("Status: AVAILABLE"));
    }

    @Test
    void unknownIdIsTranslatedToHttp404() {
        EquipmentNotFoundException ex = org.junit.jupiter.api.Assertions.assertThrows(
                EquipmentNotFoundException.class,
                () -> controller.getEquipmentById(9999));

        ResponseEntity<String> response = controller.handleNotFound(ex);

        assertEquals(404, response.getStatusCode().value());
        assertEquals("Equipment with ID 9999 was not found.", response.getBody());
    }

    @Test
    void pageControllerFillsTheModelAndReturnsTemplateName() {
        EquipmentPageController page = new EquipmentPageController(service);
        Model model = new ConcurrentModel();

        String view = page.showPage(model);

        assertEquals("equipment", view);
        assertEquals("Welcome to Equipment Management", model.getAttribute("message"));
        assertTrue(model.getAttribute("equipmentList") != null);
    }
}
