
package com.aethera.backend.repository;

import com.aethera.backend.entity.Requirement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RequirementRepository
        extends JpaRepository<Requirement, Long> {
}
