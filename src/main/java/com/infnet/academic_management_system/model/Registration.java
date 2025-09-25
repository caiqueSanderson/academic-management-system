package com.infnet.academic_management_system.model;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Document(collection = "registrations")
public class Registration {
    @Id
    private String id;
    private Student student;
    private Course course;
    private Double grade;
}
