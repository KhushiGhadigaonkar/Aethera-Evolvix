
package com.aethera.backend.service;

import com.aethera.backend.entity.Requirement;
import com.aethera.backend.repository.RequirementRepository;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class RequirementService {

    private final RequirementRepository requirementRepository;

    public RequirementService(RequirementRepository requirementRepository) {
        this.requirementRepository = requirementRepository;
    }

    public Requirement createRequirement(Requirement requirement) {
        return requirementRepository.save(requirement);
    }

    public List<Requirement> getAllRequirements() {
        return requirementRepository.findAll();
    }

    public Requirement getRequirementById(Long id) {
        return requirementRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Requirement not found with ID: " + id));
    }

    public void deleteRequirement(Long id) {
        requirementRepository.deleteById(id);
    }
}
