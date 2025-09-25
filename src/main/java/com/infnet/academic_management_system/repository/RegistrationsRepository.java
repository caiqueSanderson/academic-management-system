package com.infnet.academic_management_system.repository;

import com.infnet.academic_management_system.model.Course;
import com.infnet.academic_management_system.model.Registration;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface RegistrationsRepository extends MongoRepository<Registration, String> {
    List<Registration> findByCourse(Course course);
    List<Registration> findByCourseIdAndGradeGreaterThanEqual(String courseId, Double grade);
    List<Registration> findByCourseIdAndGradeLessThan(String courseId, Double grade);
    boolean existsByStudentIdAndCourseId(String studentId, String courseId);
}
