package com.edutech.progressive;
import com.edutech.progressive.config.DatabaseConnectionManager;
import com.edutech.progressive.entity.Teacher;
import com.edutech.progressive.service.impl.TeacherServiceImplJdbc;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class DayEightTest {

    private TeacherServiceImplJdbc teacherService;

    @BeforeEach
    void setUp() throws Exception {

        try (Connection connection = DatabaseConnectionManager.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement("DELETE FROM teacher")) {

            statement.executeUpdate();
        }

        teacherService = new TeacherServiceImplJdbc(
                new com.edutech.progressive.dao.TeacherDAOImpl()
        );
    }


    @Test
    void testAddTeacherAndGetTeacherById_Day8() throws Exception {

        Teacher teacher = new Teacher(
                0,
                "Arun Kumar",
                "Java",
                "9876543210",
                "arun@gmail.com",
                5
        );

        Integer generatedId = teacherService.addTeacher(teacher);

        assertNotNull(generatedId);
        assertTrue(generatedId > 0);

        Teacher result = teacherService.getTeacherById(generatedId);

        assertNotNull(result);
        assertEquals("Arun Kumar", result.getFullName());
        assertEquals("Java", result.getSubject());
        assertEquals(5, result.getYearsOfExperience());
    }

    @Test
    void testUpdateTeacher_Day8() throws Exception {

        Teacher teacher = new Teacher(
                0,
                "Bala Kumar",
                "Python",
                "9876543211",
                "bala@gmail.com",
                3
        );

        Integer id = teacherService.addTeacher(teacher);

        Teacher updatedTeacher = new Teacher(
                id,
                "Bala Raj",
                "Spring Boot",
                "9999999999",
                "balaraj@gmail.com",
                7
        );

        teacherService.updateTeacher(updatedTeacher);

        Teacher result = teacherService.getTeacherById(id);

        assertNotNull(result);
        assertEquals("Bala Raj", result.getFullName());
        assertEquals("Spring Boot", result.getSubject());
        assertEquals("9999999999", result.getContactNumber());
        assertEquals("balaraj@gmail.com", result.getEmail());
        assertEquals(7, result.getYearsOfExperience());
    }

    @Test
    void testDeleteTeacher_Day8() throws Exception {

        Teacher teacher = new Teacher(
                0,
                "Charan",
                "React",
                "9876543212",
                "charan@gmail.com",
                4
        );

        Integer id = teacherService.addTeacher(teacher);

        assertNotNull(teacherService.getTeacherById(id));

        teacherService.deleteTeacher(id);

        Teacher result = teacherService.getTeacherById(id);

        assertNull(result);
    }


    @Test
    void testGetAllTeachers_Day8() throws Exception {

        teacherService.addTeacher(
                new Teacher(
                        0,
                        "David",
                        "Java",
                        "9876543213",
                        "david@gmail.com",
                        6
                )
        );

        teacherService.addTeacher(
                new Teacher(
                        0,
                        "Elango",
                        "Angular",
                        "9876543214",
                        "elango@gmail.com",
                        2
                )
        );

        List<Teacher> teachers = teacherService.getAllTeachers();

        assertNotNull(teachers);
        assertEquals(2, teachers.size());

        assertTrue(
                teachers.stream()
                        .anyMatch(t -> t.getFullName().equals("David"))
        );

        assertTrue(
                teachers.stream()
                        .anyMatch(t -> t.getFullName().equals("Elango"))
        );
    }


    @Test
    void testGetTeacherSortedByExperience_Day8() throws Exception {

        teacherService.addTeacher(
                new Teacher(
                        0,
                        "Senior Teacher",
                        "Java",
                        "9876543215",
                        "senior@gmail.com",
                        15
                )
        );

        teacherService.addTeacher(
                new Teacher(
                        0,
                        "Junior Teacher",
                        "Python",
                        "9876543216",
                        "junior@gmail.com",
                        2
                )
        );

        teacherService.addTeacher(
                new Teacher(
                        0,
                        "Mid Teacher",
                        "React",
                        "9876543217",
                        "mid@gmail.com",
                        8
                )
        );

        List<Teacher> teachers =
                teacherService.getTeacherSortedByExperience();

        assertNotNull(teachers);
        assertEquals(3, teachers.size());

        // Verify ascending order
        assertEquals(2, teachers.get(0).getYearsOfExperience());
        assertEquals(8, teachers.get(1).getYearsOfExperience());
        assertEquals(15, teachers.get(2).getYearsOfExperience());
    }
}