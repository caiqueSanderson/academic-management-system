package com.infnet.academic_management_system.model;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

public class CourseTest {
    @Test
    void builder_shouldCreateCourseCorrectly() {
        Course course = Course.builder()
                .id("1")
                .name("Engenharia de Software")
                .code("ENG-SW-01")
                .build();

        assertThat(course).isNotNull();
        assertThat(course.getId()).isEqualTo("1");
        assertThat(course.getName()).isEqualTo("Engenharia de Software");
        assertThat(course.getCode()).isEqualTo("ENG-SW-01");
        assertThat(course.getRegistrations()).isNull();
    }

    @Test
    void setters_shouldUpdateFields() {
        Course course = new Course();
        course.setId("2");
        course.setName("Banco de Dados");
        course.setCode("BD-01");

        assertThat(course.getId()).isEqualTo("2");
        assertThat(course.getName()).isEqualTo("Banco de Dados");
        assertThat(course.getCode()).isEqualTo("BD-01");
    }
}
