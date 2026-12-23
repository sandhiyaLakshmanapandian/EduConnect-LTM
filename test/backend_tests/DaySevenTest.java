package com.edutech.progressive;

import com.edutech.progressive.dao.StudentDAOImpl;
import com.edutech.progressive.entity.Student;
import com.edutech.progressive.service.impl.StudentServiceImplJdbc;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.util.Date;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class DaySevenTest {

    private StudentDAOImpl studentDAO;
    private StudentServiceImplJdbc studentService;

    @BeforeEach
    public void setUp() throws Exception {

        studentDAO = new StudentDAOImpl();
        studentService = new StudentServiceImplJdbc(studentDAO);

        try (Connection connection = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/mydb",
                "root",
                "root");
                Statement statement = connection.createStatement()) {

            statement.executeUpdate("DELETE FROM student");
        }
    }

    private Student createStudent(String name, String email) {

        return new Student(
                0,
                name,
                new Date(),
                "9876543210",
                email,
                "Chennai");
    }

    @Test
    public void testAddStudentAndGetStudentById_Day7() throws Exception {

        Student student = createStudent(
                "John",
                "john@gmail.com");

        int generatedId = studentDAO.addStudent(student);

        assertTrue(generatedId > 0);
        assertEquals(generatedId, student.getStudentId());

        Student result = studentDAO.getStudentById(generatedId);

        assertNotNull(result);
        assertEquals(generatedId, result.getStudentId());
        assertEquals("John", result.getFullName());
        assertEquals("john@gmail.com", result.getEmail());
    }

    @Test
    public void testUpdateStudent_Day7() throws Exception {

        Student student = createStudent(
                "John",
                "john@gmail.com");

        int studentId = studentDAO.addStudent(student);

        Student updatedStudent = createStudent(
                "John Updated",
                "johnupdated@gmail.com");

        updatedStudent.setStudentId(studentId);
        updatedStudent.setContactNumber("9000000000");
        updatedStudent.setAddress("Salem");

        studentDAO.updateStudent(updatedStudent);

        Student result = studentDAO.getStudentById(studentId);

        assertNotNull(result);
        assertEquals(studentId, result.getStudentId());
        assertEquals("John Updated", result.getFullName());
        assertEquals("johnupdated@gmail.com", result.getEmail());
        assertEquals("9000000000", result.getContactNumber());
        assertEquals("Salem", result.getAddress());
    }

    @Test
    public void testDeleteStudent_Day7() throws Exception {

        Student student = createStudent(
                "Mary",
                "mary@gmail.com");

        int studentId = studentDAO.addStudent(student);

        assertNotNull(studentDAO.getStudentById(studentId));

        studentDAO.deleteStudent(studentId);

        Student result = studentDAO.getStudentById(studentId);

        assertNull(result);
    }

    @Test
    public void testGetAllStudents_Day7() throws Exception {

        studentDAO.addStudent(
                createStudent("John", "john@gmail.com"));

        studentDAO.addStudent(
                createStudent("Mary", "mary@gmail.com"));

        studentDAO.addStudent(
                createStudent("David", "david@gmail.com"));

        List<Student> students = studentDAO.getAllStudents();

        assertNotNull(students);
        assertEquals(3, students.size());

        assertTrue(
                students.stream()
                        .anyMatch(student -> "John".equals(student.getFullName())));

        assertTrue(
                students.stream()
                        .anyMatch(student -> "Mary".equals(student.getFullName())));

        assertTrue(
                students.stream()
                        .anyMatch(student -> "David".equals(student.getFullName())));
    }

    @Test
    public void testGetAllStudentsSortedByNameThroughService_Day7()
            throws Exception {

        studentDAO.addStudent(
                createStudent("Zara", "zara@gmail.com"));

        studentDAO.addStudent(
                createStudent("John", "john@gmail.com"));

        studentDAO.addStudent(
                createStudent("Adam", "adam@gmail.com"));

        List<Student> result = studentService.getAllStudentSortedByName();

        assertNotNull(result);
        assertEquals(3, result.size());

        assertEquals("Adam", result.get(0).getFullName());
        assertEquals("John", result.get(1).getFullName());
        assertEquals("Zara", result.get(2).getFullName());
    }
}