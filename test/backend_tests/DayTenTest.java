package com.edutech.progressive;

import com.edutech.progressive.controller.CourseController;
import com.edutech.progressive.controller.StudentController;
import com.edutech.progressive.entity.Student;

import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

public class DayTenTest {

  
    @Test
    void testCourseControllerRestControllerAnnotation_Day10() {

        RestController annotation = CourseController.class.getAnnotation(RestController.class);

        assertNotNull(
                annotation,
                "CourseController must be annotated with @RestController");
    }

    // Test 2: Verify StudentController uses @RestController
    @Test
    void testStudentControllerRestControllerAnnotation_Day10() {

        RestController annotation = StudentController.class.getAnnotation(RestController.class);

        assertNotNull(
                annotation,
                "StudentController must be annotated with @RestController");
    }

    // Test 3: Verify Student implements Comparable
    @Test
    void testStudentComparableConcept_Day10() {

        assertTrue(
                Comparable.class.isAssignableFrom(Student.class),
                "Student must implement Comparable<Student>");
    }

    // Test 4: Verify compareTo() sorts students by fullName
    @Test
    void testStudentCompareToByFullName_Day10() {

        Student student1 = new Student(
                1,
                "Arun",
                new Date(),
                "9876543210",
                "arun@gmail.com",
                "Chennai");

        Student student2 = new Student(
                2,
                "Bala",
                new Date(),
                "9876543211",
                "bala@gmail.com",
                "Chennai");

        Student student3 = new Student(
                3,
                "Arun",
                new Date(),
                "9876543212",
                "arun2@gmail.com",
                "Chennai");

        assertTrue(
                student1.compareTo(student2) < 0,
                "Arun should come before Bala");

        assertTrue(
                student2.compareTo(student1) > 0,
                "Bala should come after Arun");

        assertEquals(
                0,
                student1.compareTo(student3),
                "Students with the same fullName should be considered equal for sorting");
    }
}