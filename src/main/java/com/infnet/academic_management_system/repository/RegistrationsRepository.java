package com.infnet.academic_management_system.repository;

import com.infnet.academic_management_system.model.Discipline;
import com.infnet.academic_management_system.model.Registration;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RegistrationsRepository extends JpaRepository<Registration, Long> {
    List<Registration> findByDiscipline(Discipline discipline);
}
