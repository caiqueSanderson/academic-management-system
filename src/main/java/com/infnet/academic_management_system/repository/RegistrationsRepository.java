package com.infnet.academic_management_system.repository;

import com.infnet.academic_management_system.model.Course;
import com.infnet.academic_management_system.model.Registration;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Arrays;
import java.util.List;

public interface RegistrationsRepository extends JpaRepository<Registration, Long> {
    List<Registration> findByCourse(Course course);
    List<Registration> findByCourseIdAndGradeGreaterThanEqual(Long courseId, Double grade);
    List<Registration> findByCourseIdAndGradeLessThan(Long courseId, Double grade);
    boolean existsByStudentIdAndCourseId(Long studentId, Long courseId);
}
