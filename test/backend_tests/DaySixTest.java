
package com.edutech.progressive;

import com.edutech.progressive.dao.CourseDAOImpl;
import com.edutech.progressive.entity.Course;
import com.edutech.progressive.service.impl.CourseServiceImplJdbc;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class DaySixTest {

    private CourseDAOImpl courseDAO;
    private CourseServiceImplJdbc courseService;

    @BeforeEach
    public void setUp() throws Exception {

        courseDAO = new CourseDAOImpl();
        courseService = new CourseServiceImplJdbc(courseDAO);

        try (Connection connection = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/mydb",
                "root",
                "root");
             Statement statement = connection.createStatement()) {

            statement.executeUpdate("DELETE FROM course");
        }
    }

    @Test
    public void testAddAndGetCourse_Day6() throws Exception {

        Course course = new Course(
                0,
                "Java",
                "Java Full Stack Course",
                1
        );

        int generatedId = courseDAO.addCourse(course);

        assertTrue(generatedId > 0);
        assertEquals(generatedId, course.getCourseId());

        Course result = courseDAO.getCourseById(generatedId);

        assertNotNull(result);
        assertEquals(generatedId, result.getCourseId());
        assertEquals("Java", result.getCourseName());
        assertEquals("Java Full Stack Course", result.getDescription());
        assertEquals(1, result.getTeacherId());
    }

    @Test
    public void testUpdateCourse_Day6() throws Exception {

        Course course = new Course(
                0,
                "Java",
                "Java Course",
                1
        );

        int courseId = courseDAO.addCourse(course);

        Course updatedCourse = new Course(
                courseId,
                "Spring Boot",
                "Spring Boot Backend Course",
                2
        );

        courseDAO.updateCourse(updatedCourse);

        Course result = courseDAO.getCourseById(courseId);

        assertNotNull(result);
        assertEquals(courseId, result.getCourseId());
        assertEquals("Spring Boot", result.getCourseName());
        assertEquals("Spring Boot Backend Course", result.getDescription());
        assertEquals(2, result.getTeacherId());
    }

    @Test
    public void testDeleteCourse_Day6() throws Exception {

        Course course = new Course(
                0,
                "React",
                "React Frontend Course",
                1
        );

        int courseId = courseDAO.addCourse(course);

        assertNotNull(courseDAO.getCourseById(courseId));

        courseDAO.deleteCourse(courseId);

        Course result = courseDAO.getCourseById(courseId);

        assertNull(result);
    }

    @Test
    public void testGetAllCoursesThroughService_Day6() throws Exception {

        courseDAO.addCourse(new Course(
                0,
                "Java",
                "Java Course",
                1
        ));

        courseDAO.addCourse(new Course(
                0,
                "React",
                "React Course",
                2
        ));

        List<Course> courses = courseService.getAllCourses();

        assertNotNull(courses);
        assertEquals(2, courses.size());

        assertTrue(
                courses.stream()
                        .anyMatch(course ->
                                "Java".equals(course.getCourseName()))
        );

        assertTrue(
                courses.stream()
                        .anyMatch(course ->
                                "React".equals(course.getCourseName()))
        );
    }
}

