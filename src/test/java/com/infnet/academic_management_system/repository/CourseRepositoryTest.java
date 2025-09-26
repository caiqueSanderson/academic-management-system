package com.infnet.academic_management_system.repository;

import com.infnet.academic_management_system.model.Course;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.data.mongo.DataMongoTest;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataMongoTest
public class CourseRepositoryTest {

    @Autowired
    private CourseRepository courseRepository;

    @Test
    void saveCourse_shouldPersistData() {
        Course course = Course.builder()
                .id("1")
                .name("Engenharia de Software")
                .code("ENG-SW-01")
                .build();

        Course saved = courseRepository.save(course);

        assertThat(saved).isNotNull();
        assertThat(saved.getId()).isEqualTo("1");
        assertThat(saved.getName()).isEqualTo("Engenharia de Software");
    }

    @Test
    void findById_shouldReturnCourse() {
        Course course = Course.builder()
                .id("2")
                .name("Banco de Dados")
                .code("BD-01")
                .build();
        courseRepository.save(course);

        Optional<Course> found = courseRepository.findById("2");
        assertThat(found).isPresent();
        assertThat(found.get().getName()).isEqualTo("Banco de Dados");
    }

    @Test
    void deleteCourse_shouldRemoveFromRepository() {
        Course course = Course.builder()
                .id("3")
                .name("Redes de Computadores")
                .code("RC-01")
                .build();
        courseRepository.save(course);

        courseRepository.deleteById("3");
        Optional<Course> deleted = courseRepository.findById("3");
        assertThat(deleted).isNotPresent();
    }
}
