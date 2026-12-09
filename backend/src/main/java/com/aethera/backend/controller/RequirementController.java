
package com.aethera.backend.controller;

import com.aethera.backend.entity.Requirement;
import com.aethera.backend.service.RequirementService;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/requirements")
@CrossOrigin(origins = "http://localhost:3000")
public class RequirementController {

    private final RequirementService requirementService;

    public RequirementController(RequirementService requirementService) {
        this.requirementService = requirementService;
    }

    // Create a new requirement
    @PostMapping
    public Requirement createRequirement(@RequestBody Requirement requirement) {
        return requirementService.createRequirement(requirement);
    }

    // Get all requirements
    @GetMapping
    public List<Requirement> getAllRequirements() {
        return requirementService.getAllRequirements();
    }

    // Get a requirement by ID
    @GetMapping("/{id}")
    public Requirement getRequirementById(@PathVariable Long id) {
        return requirementService.getRequirementById(id);
    }

    // Delete a requirement
    @DeleteMapping("/{id}")
    public String deleteRequirement(@PathVariable Long id) {
        requirementService.deleteRequirement(id);
        return "Requirement deleted successfully!";
    }
}