package com.infnet.academic_management_system.config;

import com.infnet.academic_management_system.model.Teacher;
import com.infnet.academic_management_system.repository.TeacherRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {
    @Bean
    public CommandLineRunner init(TeacherRepository teacherRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            if (teacherRepository.count() == 0) { // só cria se estiver vazio
                Teacher teacher = Teacher.builder()
                        .name("Admin")
                        .cpf("12345678901")
                        .email("admin@teste.com")
                        .password(passwordEncoder.encode("admin123"))
                        .build();

                teacherRepository.save(teacher);
            }
        };
    }
}
