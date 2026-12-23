package com.edutech.progressive;

import com.edutech.progressive.controller.TeacherController;
import com.edutech.progressive.entity.Course;
import com.edutech.progressive.entity.Student;
import com.edutech.progressive.entity.Teacher;

import org.junit.jupiter.api.Test;
import org.springframework.web.bind.annotation.RestController;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;

import static org.junit.jupiter.api.Assertions.*;

public class DayElevenTest {

    @Test
    void testTeacherControllerRestController_Day11() {

        assertNotNull(
                TeacherController.class.getAnnotation(RestController.class),
                "TeacherController must be annotated with @RestController");
    }

    @Test
    void testCourseJpaEntityMapping_Day11() {

        assertNotNull(
                Course.class.getAnnotation(Entity.class),
                "Course must be annotated with @Entity");

        try {
            assertNotNull(
                    Course.class.getDeclaredField("courseId")
                            .getAnnotation(Id.class),
                    "courseId must be annotated with @Id");

            assertNotNull(
                    Course.class.getDeclaredField("courseId")
                            .getAnnotation(GeneratedValue.class),
                    "courseId must use @GeneratedValue");

        } catch (NoSuchFieldException e) {
            fail("Course must contain courseId field");
        }
    }

    @Test
    void testStudentJpaEntityMapping_Day11() {

        assertNotNull(
                Student.class.getAnnotation(Entity.class),
                "Student must be annotated with @Entity");

        try {
            assertNotNull(
                    Student.class.getDeclaredField("studentId")
                            .getAnnotation(Id.class),
                    "studentId must be annotated with @Id");

            assertNotNull(
                    Student.class.getDeclaredField("studentId")
                            .getAnnotation(GeneratedValue.class),
                    "studentId must use @GeneratedValue");

        } catch (NoSuchFieldException e) {
            fail("Student must contain studentId field");
        }
    }

    @Test
    void testStudentComparableByName_Day11() {

        Student student1 = new Student(1, "Arun", null,
                "9876543210", "arun@gmail.com", "Chennai");

        Student student2 = new Student(2, "Bala", null,
                "9876543211", "bala@gmail.com", "Chennai");

        assertTrue(
                student1.compareTo(student2) < 0,
                "Student comparison must be based on fullName");

        assertTrue(
                student2.compareTo(student1) > 0,
                "Student comparison must be based on fullName");
    }

    @Test
    void testTeacherComparableByExperience_Day11() {

        Teacher teacher1 = new Teacher(1, "Arun", "Java",
                "9876543210", "arun@gmail.com", 5);

        Teacher teacher2 = new Teacher(2, "Bala", "Spring Boot",
                "9876543211", "bala@gmail.com", 10);

        assertTrue(
                teacher1.compareTo(teacher2) < 0,
                "Teacher with lower experience should come first");

        assertTrue(
                teacher2.compareTo(teacher1) > 0,
                "Teacher with higher experience should come later");
    }
}