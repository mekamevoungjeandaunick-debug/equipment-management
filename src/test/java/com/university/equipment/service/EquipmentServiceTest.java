package com.university.equipment.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.university.equipment.exception.EquipmentNotFoundException;
import com.university.equipment.model.Category;
import com.university.equipment.model.GenericEquipment;
import com.university.equipment.model.Status;

class EquipmentServiceTest {

    private FakeEquipmentRepository repository;
    private EquipmentService service;

    @BeforeEach
    void setUp() {
        repository = new FakeEquipmentRepository();
        service = new EquipmentService(repository);
    }

    @Test
    void shouldAddEquipment() {
        service.addEquipment("Dell Latitude", Category.COMPUTER, Status.AVAILABLE);

        assertEquals(1, service.getAllEquipment().size());
        assertEquals("Dell Latitude", service.getAllEquipment().get(0).getName());
    }

    @Test
    void shouldRejectBlankName() {
        assertThrows(IllegalArgumentException.class,
                () -> service.addEquipment(" ", Category.COMPUTER, Status.AVAILABLE));
    }

    @Test
    void shouldRejectDuplicateNameIgnoringCase() {
        service.addEquipment("Dell Latitude", Category.COMPUTER, Status.AVAILABLE);

        assertThrows(IllegalArgumentException.class,
                () -> service.addEquipment("dell latitude", Category.COMPUTER, Status.AVAILABLE));
    }

    @Test
    void shouldRejectDuplicateNameWithSurroundingSpaces() {
        service.addEquipment("Dell Latitude", Category.COMPUTER, Status.AVAILABLE);

        assertThrows(IllegalArgumentException.class,
                () -> service.addEquipment("  Dell Latitude  ", Category.COMPUTER, Status.AVAILABLE));
    }

    @Test
    void shouldRejectMissingCategoryOrStatus() {
        assertThrows(IllegalArgumentException.class,
                () -> service.addEquipment("Printer", null, Status.AVAILABLE));
        assertThrows(IllegalArgumentException.class,
                () -> service.addEquipment("Printer", Category.PRINTER, null));
    }

    @Test
    void shouldDeleteAvailableEquipment() {
        service.addEquipment("Epson Projector", Category.PROJECTOR, Status.AVAILABLE);
        int id = service.getAllEquipment().get(0).getId();

        service.deleteEquipment(id);

        assertTrue(service.getAllEquipment().isEmpty());
    }

    @Test
    void shouldRejectDeletingLoanedEquipment() {
        service.addEquipment("Dell Latitude", Category.COMPUTER, Status.LOANED);
        int id = service.getAllEquipment().get(0).getId();

        assertThrows(IllegalStateException.class, () -> service.deleteEquipment(id));
        assertEquals(1, service.getAllEquipment().size());
    }

    @Test
    void shouldRejectDeletingUnknownEquipment() {
        assertThrows(EquipmentNotFoundException.class,
                () -> service.deleteEquipment(99999));
    }

    @Test
    void shouldStartIdsAt1001ForEmptyRepository() {
        service.addEquipment("Printer", Category.PRINTER, Status.AVAILABLE);

        assertEquals(1001, service.getAllEquipment().get(0).getId());
    }

    @Test
    void shouldNotReuseExistingIds() {
        repository.save(new GenericEquipment(1001, "Old A", Category.OTHER));
        repository.save(new GenericEquipment(1002, "Old B", Category.OTHER));

        EquipmentService fresh = new EquipmentService(repository);
        fresh.addEquipment("New", Category.OTHER, Status.AVAILABLE);

        assertEquals(1003, fresh.getAllEquipment().get(2).getId());
    }

    @Test
    void shouldFindEquipmentById() {
        service.addEquipment("Dell Latitude", Category.COMPUTER, Status.AVAILABLE);

        assertEquals("Dell Latitude", service.getEquipmentById(1001).getName());
    }

    @Test
    void shouldThrowWhenIdIsUnknown() {
        assertThrows(EquipmentNotFoundException.class,
                () -> service.getEquipmentById(5));
    }

    @Test
    void shouldSearchByPartialNameIgnoringCase() {
        service.addEquipment("Dell Latitude", Category.COMPUTER, Status.AVAILABLE);
        service.addEquipment("Epson Projector", Category.PROJECTOR, Status.AVAILABLE);

        assertEquals(1, service.searchByName("  DELL ").size());
        assertEquals(2, service.searchByName("").size());
        assertTrue(service.searchByName("zzz").isEmpty());
    }
}
