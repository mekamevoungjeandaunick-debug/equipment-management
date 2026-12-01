package com.university.equipment.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.university.equipment.service.EquipmentService;

/**
 * Returns the name of a Thymeleaf template. The Model carries data to it.
 */
@Controller
public class EquipmentPageController {

    private final EquipmentService service;

    public EquipmentPageController(EquipmentService service) {
        this.service = service;
    }

    @GetMapping("/equipment-page")
    public String showPage(Model model) {

        model.addAttribute("message", "Welcome to Equipment Management");
        model.addAttribute("equipmentList", service.getAllEquipment());

        // resolved to src/main/resources/templates/equipment.html
        return "equipment";
    }
}
