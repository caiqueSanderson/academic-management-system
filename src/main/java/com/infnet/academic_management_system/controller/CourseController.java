package com.infnet.academic_management_system.controller;

import com.infnet.academic_management_system.model.Course;
import com.infnet.academic_management_system.model.Registration;
import com.infnet.academic_management_system.service.CourseService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/courses")
public class CourseController {
    private final CourseService courseService;

    public CourseController(CourseService courseService){
        this.courseService = courseService;
    }

    @PostMapping
    public ResponseEntity<Course> createCourse(@RequestBody Course course){
        return ResponseEntity.ok(courseService.registerCourse(course));
    }

    @GetMapping
    public ResponseEntity<List<Course>> listAll(){
        return ResponseEntity.ok(courseService.listCourse());
    }

    @PostMapping("/{courseId}/allocate/{studentId}")
    public ResponseEntity<Registration> allocateStudent(@PathVariable String courseId, @PathVariable String studentId){
        return ResponseEntity.ok(courseService.allocateStudentToCourse(courseId, studentId));
    }
}
