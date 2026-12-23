package com.edutech.progressive;

import com.edutech.progressive.entity.Student;
import com.edutech.progressive.entity.Teacher;
import org.junit.jupiter.api.Test;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

public class DayTwoTest {

    @Test
    public void testStudentParameterizedConstructor_Day2() {

        Date dob = new Date();

        Student student = new Student(
                101,
                "John",
                dob,
                "9876543210",
                "john@gmail.com",
                "Chennai");

        assertEquals(101, student.getStudentId());
        assertEquals("John", student.getFullName());
        assertEquals(dob, student.getDateOfBirth());
        assertEquals("9876543210", student.getContactNumber());
        assertEquals("john@gmail.com", student.getEmail());
        assertEquals("Chennai", student.getAddress());
    }

    @Test
    public void testTeacherParameterizedConstructor_Day2() {

        Teacher teacher = new Teacher(
                201,
                "Mary",
                "English",
                "9876543211",
                "mary@gmail.com",
                8);

        assertEquals(201, teacher.getTeacherId());
        assertEquals("Mary", teacher.getFullName());
        assertEquals("English", teacher.getSubject());
        assertEquals("9876543211", teacher.getContactNumber());
        assertEquals("mary@gmail.com", teacher.getEmail());
        assertEquals(8, teacher.getYearsOfExperience());
    }

    @Test
    public void testStudentAndTeacherSettersAndGetters_Day2() {

        Date dob = new Date();

        Student student = new Student();

        student.setStudentId(102);
        student.setFullName("Sophie");
        student.setDateOfBirth(dob);
        student.setContactNumber("9000000000");
        student.setEmail("sophie@gmail.com");
        student.setAddress("Salem");

        assertEquals(102, student.getStudentId());
        assertEquals("Sophie", student.getFullName());
        assertEquals(dob, student.getDateOfBirth());
        assertEquals("9000000000", student.getContactNumber());
        assertEquals("sophie@gmail.com", student.getEmail());
        assertEquals("Salem", student.getAddress());

        Teacher teacher = new Teacher();

        teacher.setTeacherId(202);
        teacher.setFullName("David");
        teacher.setSubject("Mathematics");
        teacher.setContactNumber("9111111111");
        teacher.setEmail("david@gmail.com");
        teacher.setYearsOfExperience(10);

        assertEquals(202, teacher.getTeacherId());
        assertEquals("David", teacher.getFullName());
        assertEquals("Mathematics", teacher.getSubject());
        assertEquals("9111111111", teacher.getContactNumber());
        assertEquals("david@gmail.com", teacher.getEmail());
        assertEquals(10, teacher.getYearsOfExperience());
    }
}
