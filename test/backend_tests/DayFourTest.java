package com.edutech.progressive;

import com.edutech.progressive.dao.CourseDAO;
import com.edutech.progressive.dao.StudentDAO;
import com.edutech.progressive.dao.TeacherDAO;
import com.edutech.progressive.entity.Course;
import com.edutech.progressive.entity.Student;
import com.edutech.progressive.entity.Teacher;
import com.edutech.progressive.service.impl.CourseServiceImplJdbc;
import com.edutech.progressive.service.impl.StudentServiceImplJdbc;
import com.edutech.progressive.service.impl.TeacherServiceImplJdbc;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class DayFourTest {

    @Test
    public void testCourseServiceConstructorInjection_Day4() {

        CourseDAO courseDAO = new CourseDAO() {
            @Override
            public int addCourse(Course course) {
                return 101;
            }

            @Override
            public Course getCourseById(int courseId) {
                return new Course(courseId, "Java", "Java Course", 1);
            }

            @Override
            public void updateCourse(Course course) {
            }

            @Override
            public void deleteCourse(int courseId) {
            }

            @Override
            public List<Course> getAllCourses() {
                return List.of(
                        new Course(1, "Java", "Java Course", 1),
                        new Course(2, "React", "React Course", 2));
            }
        };

        CourseServiceImplJdbc service = new CourseServiceImplJdbc(courseDAO);

        assertNotNull(service);
        assertEquals(101, service.addCourse(
                new Course(101, "Spring Boot", "Backend Course", 1)));
    }

    @Test
    public void testStudentServiceDelegatesToDAO_Day4() {

        StudentDAO studentDAO = new StudentDAO() {
            @Override
            public int addStudent(Student student) {
                return 201;
            }

            @Override
            public Student getStudentById(int studentId) {
                return new Student();
            }

            @Override
            public void updateStudent(Student student) {
            }

            @Override
            public void deleteStudent(int studentId) {
            }

            @Override
            public List<Student> getAllStudents() {
                return List.of(new Student(), new Student());
            }
        };

        StudentServiceImplJdbc service = new StudentServiceImplJdbc(studentDAO);

        Integer result = service.addStudent(new Student());

        assertNotNull(result);
        assertEquals(201, result);

        assertNotNull(service.getAllStudents());
        assertEquals(2, service.getAllStudents().size());
    }

    @Test
    public void testTeacherServiceDelegatesToDAO_Day4() {

        TeacherDAO teacherDAO = new TeacherDAO() {
            @Override
            public int addTeacher(Teacher teacher) {
                return 301;
            }

            @Override
            public Teacher getTeacherById(int teacherId) {
                return new Teacher();
            }

            @Override
            public void updateTeacher(Teacher teacher) {
            }

            @Override
            public void deleteTeacher(int teacherId) {
            }

            @Override
            public List<Teacher> getAllTeachers() {
                return List.of(new Teacher(), new Teacher());
            }
        };

        TeacherServiceImplJdbc service = new TeacherServiceImplJdbc(teacherDAO);

        Integer result = service.addTeacher(new Teacher());

        assertNotNull(result);
        assertEquals(301, result);

        assertNotNull(service.getAllTeachers());
        assertEquals(2, service.getAllTeachers().size());
    }

    @Test
    public void testAllJdbcServicesAcceptDAOImplementation_Day4() {

        CourseDAO courseDAO = new CourseDAO() {
            public int addCourse(Course course) {
                return 1;
            }

            public Course getCourseById(int id) {
                return null;
            }

            public void updateCourse(Course course) {
            }

            public void deleteCourse(int id) {
            }

            public List<Course> getAllCourses() {
                return List.of();
            }
        };

        StudentDAO studentDAO = new StudentDAO() {
            public int addStudent(Student student) {
                return 1;
            }

            public Student getStudentById(int id) {
                return null;
            }

            public void updateStudent(Student student) {
            }

            public void deleteStudent(int id) {
            }

            public List<Student> getAllStudents() {
                return List.of();
            }
        };

        TeacherDAO teacherDAO = new TeacherDAO() {
            public int addTeacher(Teacher teacher) {
                return 1;
            }

            public Teacher getTeacherById(int id) {
                return null;
            }

            public void updateTeacher(Teacher teacher) {
            }

            public void deleteTeacher(int id) {
            }

            public List<Teacher> getAllTeachers() {
                return List.of();
            }
        };

        assertNotNull(new CourseServiceImplJdbc(courseDAO));
        assertNotNull(new StudentServiceImplJdbc(studentDAO));
        assertNotNull(new TeacherServiceImplJdbc(teacherDAO));
    }
}
