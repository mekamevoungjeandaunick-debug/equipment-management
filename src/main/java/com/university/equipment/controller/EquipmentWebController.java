package com.university.equipment.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.university.equipment.exception.EquipmentNotFoundException;
import com.university.equipment.model.Equipment;
import com.university.equipment.service.EquipmentService;

/**
 * Web controller returning plain text. Spring injects the service; the
 * business rules stay in the service layer.
 */
@RestController
public class EquipmentWebController {

    private final EquipmentService service;

    public EquipmentWebController(EquipmentService service) {
        this.service = service;
    }

    // GET /hello
    @GetMapping("/hello")
    public String hello() {
        return "Hello, Spring Boot!";
    }

    // GET /equipment  or  GET /equipment?name=dell
    @GetMapping("/equipment")
    public String listEquipment(
            @RequestParam(name = "name", required = false) String name) {

        List<Equipment> equipment = (name == null || name.isBlank())
                ? service.getAllEquipment()
                : service.searchByName(name);

        return format(equipment);
    }

    // GET /equipment/1001
    @GetMapping("/equipment/{id}")
    public String getEquipmentById(@PathVariable("id") int id) {

        Equipment equipment = service.getEquipmentById(id);

        return "ID: " + equipment.getId() + "\n"
                + "Name: " + equipment.getName() + "\n"
                + "Category: " + equipment.getCategory() + "\n"
                + "Status: " + equipment.getStatus() + "\n"
                + "Description: " + equipment.getDescription();
    }

    // GET /search?name=dell
    @GetMapping("/search")
    public String searchEquipment(@RequestParam("name") String name) {
        return format(service.searchByName(name));
    }

    // Unknown id: answer with HTTP status 404 instead of an error page
    @ExceptionHandler(EquipmentNotFoundException.class)
    public ResponseEntity<String> handleNotFound(EquipmentNotFoundException ex) {
        return ResponseEntity.status(404)
                .contentType(MediaType.TEXT_PLAIN)
                .body(ex.getMessage());
    }

    private String format(List<Equipment> equipment) {

        if (equipment.isEmpty()) {
            return "No equipment found.";
        }

        return equipment.stream()
                .map(e -> e.getId() + " - " + e.getName()
                        + " - " + e.getCategory()
                        + " - " + e.getStatus())
                .collect(Collectors.joining("\n"));
    }
}
