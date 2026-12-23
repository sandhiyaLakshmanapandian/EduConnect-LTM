package com.edutech.progressive.controller;

import com.edutech.progressive.entity.Enrollment;
import com.edutech.progressive.service.EnrollmentService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController 
@RequestMapping ("/enrollment")

public class EnrollmentController {

    private EnrollmentService enrollmentService;

    

    public EnrollmentController(EnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }

    @GetMapping 
    public ResponseEntity<List<Enrollment>> getAllEnrollments() {
        return ResponseEntity.status(200).body(enrollmentService.getAllEnrollments());

    }

    @PostMapping 

    public ResponseEntity<Integer> createEnrollment(@RequestBody Enrollment enrollment) {
       return ResponseEntity.status(201).body(enrollmentService.createEnrollment(enrollment));

    }
    @PutMapping ("/{enrollmentId}")

    public ResponseEntity<Void> updateEnrollment(@PathVariable  int enrollmentId, @RequestBody Enrollment enrollment) {

        enrollmentService.updateEnrollment(enrollment);

        return ResponseEntity.status(200).build();
    }

    @GetMapping ("/{enrollmentId}")

    public ResponseEntity<Enrollment> getEnrollmentById(int enrollmentId) {
        return ResponseEntity.status(200).body(enrollmentService.getEnrollmentById(enrollmentId));

    }

    @GetMapping ("/student/{studentId}")


    public ResponseEntity<List<Enrollment>> getAllEnrollmentsByStudent(int studentId) {
        return ResponseEntity.status(201).body(enrollmentService.getAllEnrollmentsByStudent(studentId));

    }
     @GetMapping ("/course/{courseId}")


    public ResponseEntity<List<Enrollment>> getAllEnrollmentsByCourse(int courseId) {
         return ResponseEntity.status(201).body(enrollmentService.getAllEnrollmentsByCourse(courseId));

    }

}
