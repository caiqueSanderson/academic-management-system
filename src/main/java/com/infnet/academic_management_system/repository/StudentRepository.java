package com.infnet.academic_management_system.repository;

import com.infnet.academic_management_system.model.Student;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface StudentRepository extends MongoRepository<Student, String> {
}
