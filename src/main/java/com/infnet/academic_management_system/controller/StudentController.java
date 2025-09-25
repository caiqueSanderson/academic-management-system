package com.infnet.academic_management_system.controller;

import com.infnet.academic_management_system.model.Registration;
import com.infnet.academic_management_system.model.Student;
import com.infnet.academic_management_system.service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {
    private final StudentService studentService;

    public StudentController(StudentService studentService){
        this.studentService = studentService;
    }

    @PostMapping
    public ResponseEntity<Student> createStudent(@RequestBody Student student){
        return ResponseEntity.ok(studentService.create(student));
    }

    @GetMapping
    public ResponseEntity<List<Student>> listAll(){
        return ResponseEntity.ok(studentService.listAll());
    }

    @PostMapping("/{studentId}/register/{courseId}")
    public ResponseEntity<Registration> registerCourse(@PathVariable String studentId, @PathVariable String courseId){
        return ResponseEntity.ok(studentService.register(studentId, courseId));
    }

    @PostMapping("/registration/{registrationId}/grade")
    public ResponseEntity<Registration> assignGrade(@PathVariable String registrationId, @RequestParam Double grade){
        return ResponseEntity.ok(studentService.assignGrade(registrationId, grade));
    }

    @GetMapping("/approved/{courseId}")
    public ResponseEntity<List<Student>> approved(@PathVariable String courseId){
        return ResponseEntity.ok(studentService.approvedInCourse(courseId));
    }

    @GetMapping("/reproved/{courseId}")
    public ResponseEntity<List<Student>> reproved(@PathVariable String courseId){
        return ResponseEntity.ok(studentService.reprovedInCourse(courseId));
    }
}
