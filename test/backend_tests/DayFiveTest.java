package com.edutech.progressive;

import com.edutech.progressive.entity.Student;
import com.edutech.progressive.entity.Teacher;
import com.edutech.progressive.service.impl.StudentServiceImplArraylist;
import com.edutech.progressive.service.impl.TeacherServiceImplArraylist;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Date;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class DayFiveTest {

    @BeforeEach
    public void setUp() {
        new StudentServiceImplArraylist().emptyArrayList();
        new TeacherServiceImplArraylist().emptyArrayList();
    }

    @Test
    public void testStudentComparableByName_Day5() {

        Student student1 = new Student(
                1, "John", new Date(),
                "9876543210", "john@gmail.com", "Chennai"
        );

        Student student2 = new Student(
                2, "Mary", new Date(),
                "9876543211", "mary@gmail.com", "Salem"
        );

        Student student3 = new Student(
                3, "Adam", new Date(),
                "9876543212", "adam@gmail.com", "Coimbatore"
        );

        assertTrue(student1.compareTo(student2) < 0);
        assertTrue(student2.compareTo(student3) > 0);
        assertEquals(0, student1.compareTo(student1));
    }

    @Test
    public void testTeacherComparableByExperience_Day5() {

        Teacher teacher1 = new Teacher(
                1, "John", "Java",
                "9876543210", "john@gmail.com", 5
        );

        Teacher teacher2 = new Teacher(
                2, "Mary", "React",
                "9876543211", "mary@gmail.com", 10
        );

        Teacher teacher3 = new Teacher(
                3, "David", "Angular",
                "9876543212", "david@gmail.com", 3
        );

        assertTrue(teacher1.compareTo(teacher2) < 0);
        assertTrue(teacher2.compareTo(teacher3) > 0);
        assertEquals(0, teacher1.compareTo(teacher1));
    }

    @Test
    public void testStudentListSortedByName_Day5() {

        StudentServiceImplArraylist service =
                new StudentServiceImplArraylist();

        service.addStudent(new Student(
                1, "Zara", new Date(),
                "9876543210", "zara@gmail.com", "Chennai"
        ));

        service.addStudent(new Student(
                2, "John", new Date(),
                "9876543211", "john@gmail.com", "Salem"
        ));

        service.addStudent(new Student(
                3, "Adam", new Date(),
                "9876543212", "adam@gmail.com", "Madurai"
        ));

        List<Student> result = service.getAllStudentSortedByName();

        assertNotNull(result);
        assertEquals(3, result.size());

        assertEquals("Adam", result.get(0).getFullName());
        assertEquals("John", result.get(1).getFullName());
        assertEquals("Zara", result.get(2).getFullName());
    }

    @Test
    public void testTeacherListSortedByExperience_Day5() {

        TeacherServiceImplArraylist service =
                new TeacherServiceImplArraylist();

        service.addTeacher(new Teacher(
                1, "John", "Java",
                "9876543210", "john@gmail.com", 10
        ));

        service.addTeacher(new Teacher(
                2, "Mary", "React",
                "9876543211", "mary@gmail.com", 3
        ));

        service.addTeacher(new Teacher(
                3, "David", "Angular",
                "9876543212", "david@gmail.com", 7
        ));

        List<Teacher> result = service.getTeacherSortedByExperience();

        assertNotNull(result);
        assertEquals(3, result.size());

        assertEquals(3, result.get(0).getYearsOfExperience());
        assertEquals(7, result.get(1).getYearsOfExperience());
        assertEquals(10, result.get(2).getYearsOfExperience());
    }
}

