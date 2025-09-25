package com.infnet.academic_management_system.model;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class StudentTest {
    @Test
    void testConstructorAndGettersSetters() {
        Student student = new Student();
        student.setId("s1");
        student.setName("Maria Souza");
        student.setCpf("12345678900");
        student.setEmail("maria@email.com");
        student.setPhone("9999-9999");
        student.setAddress("Rua A, 100");
        student.setRegistrations(new ArrayList<>());

        assertEquals("s1", student.getId());
        assertEquals("Maria Souza", student.getName());
        assertEquals("12345678900", student.getCpf());
        assertEquals("maria@email.com", student.getEmail());
        assertEquals("9999-9999", student.getPhone());
        assertEquals("Rua A, 100", student.getAddress());
        assertNotNull(student.getRegistrations());
    }

    @Test
    void testAllArgsConstructor() {
        Student student = new Student(
                "s1",
                "João Silva",
                "98765432100",
                "joao@email.com",
                "8888-8888",
                "Rua B, 200",
                new ArrayList<>()
        );

        assertEquals("s1", student.getId());
        assertEquals("João Silva", student.getName());
        assertEquals("98765432100", student.getCpf());
    }

    @Test
    void testEqualsAndHashCode() {
        Student s1 = new Student("s1", "Maria", "111", "maria@email.com", "9999", "Rua A", new ArrayList<>());
        Student s2 = new Student("s1", "Maria", "111", "maria@email.com", "9999", "Rua A", new ArrayList<>());
        Student s3 = new Student("s2", "João", "222", "joao@email.com", "8888", "Rua B", new ArrayList<>());

        assertEquals(s1, s2);
        assertNotEquals(s1, s3);

        assertEquals(s1.hashCode(), s2.hashCode());
        assertNotEquals(s1.hashCode(), s3.hashCode());
    }

    @Test
    void testToString() {
        Student student = new Student("s1", "Maria", "111", "maria@email.com", "9999", "Rua A", new ArrayList<>());

        String toString = student.toString();

        assertTrue(toString.contains("Maria"));
        assertTrue(toString.contains("111"));
        assertTrue(toString.contains("maria@email.com"));
    }
}
