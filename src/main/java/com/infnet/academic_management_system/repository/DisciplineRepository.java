package com.infnet.academic_management_system.repository;

import com.infnet.academic_management_system.model.Discipline;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DisciplineRepository extends JpaRepository<Discipline, Long> {
    Optional<Discipline> findByCode(String code);
}
