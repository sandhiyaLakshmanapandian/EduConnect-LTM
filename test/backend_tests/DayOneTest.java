package com.edutech.progressive;

import com.edutech.progressive.entity.Course;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DayOneTest {

    @Test
    public void testCourseDefaultConstructorAndSetters() {

        Course course = new Course();

        course.setCourseId(101);
        course.setCourseName("Java Full Stack");
        course.setDescription("Java programming course");
        course.setTeacherId(501);

        assertEquals(101, course.getCourseId());
        assertEquals("Java Full Stack", course.getCourseName());
        assertEquals("Java programming course", course.getDescription());
        assertEquals(501, course.getTeacherId());
    }

    @Test
    public void testCourseParameterizedConstructor() {

        Course course = new Course(
                102,
                "React",
                "React Frontend Development",
                502);

        assertEquals(102, course.getCourseId());
        assertEquals("React", course.getCourseName());
        assertEquals("React Frontend Development", course.getDescription());
        assertEquals(502, course.getTeacherId());
    }

    @Test
    public void testCourseSettersUpdateValues() {

        Course course = new Course(
                103,
                "Angular",
                "Angular Development",
                503);

        course.setCourseId(104);
        course.setCourseName("Spring Boot");
        course.setDescription("Spring Boot Backend Development");
        course.setTeacherId(504);

        assertEquals(104, course.getCourseId());
        assertEquals("Spring Boot", course.getCourseName());
        assertEquals("Spring Boot Backend Development", course.getDescription());
        assertEquals(504, course.getTeacherId());
    }
}
