package com.infnet.academic_management_system.repository;

import com.infnet.academic_management_system.model.Student;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.data.mongo.DataMongoTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@DataMongoTest
public class StudentRepositoryTest {
    @Autowired
    private StudentRepository studentRepository;

    @Test
    void testSaveAndFindById() {
        Student student = new Student();
        student.setId("s1");
        student.setName("Maria Souza");
        student.setCpf("12345678900");
        student.setEmail("maria@email.com");
        student.setPhone("9999-9999");
        student.setAddress("Rua A, 100");

        studentRepository.save(student);

        Student found = studentRepository.findById("s1").orElse(null);

        assertNotNull(found);
        assertEquals("Maria Souza", found.getName());
    }

    @Test
    void testFindAll() {
        Student student1 = new Student("s1", "Maria", "111", "maria@email.com", "9999", "Rua A", null);
        Student student2 = new Student("s2", "João", "222", "joao@email.com", "8888", "Rua B", null);

        studentRepository.save(student1);
        studentRepository.save(student2);

        List<Student> students = studentRepository.findAll();

        assertEquals(2, students.size());
    }
}
