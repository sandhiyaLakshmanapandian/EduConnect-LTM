package com.edutech.progressive;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.edutech.progressive.entity.Course;
import com.edutech.progressive.entity.Teacher;
import com.edutech.progressive.entity.Student;
import com.edutech.progressive.repository.CourseRepository;
import com.edutech.progressive.repository.TeacherRepository;
import com.edutech.progressive.repository.StudentRepository;
import com.edutech.progressive.service.CourseService;
import com.edutech.progressive.service.TeacherService;
import com.edutech.progressive.service.StudentService;
import com.edutech.progressive.service.impl.CourseServiceImplJpa;
import com.edutech.progressive.service.impl.TeacherServiceImplJpa;
import com.edutech.progressive.service.impl.StudentServiceImplJpa;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.MockitoAnnotations;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import java.lang.reflect.Field;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(SpringExtension.class)
@SpringBootTest(classes = EduConnectApplication.class, webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
@ActiveProfiles("test")
public class DayThirteenTest {

    private ObjectMapper objectMapper;

    @Autowired
    CourseRepository courseRepository;
    @Autowired
    TeacherRepository teacherRepository;
    @Autowired
    StudentRepository studentRepository;

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private WebApplicationContext webApplicationContext;

    @BeforeEach
    public void setUp() {
        objectMapper = new ObjectMapper();
        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
        String url = "jdbc:mysql://localhost:3306/mydb";
        String user = "root";
        String password = "root";
        try (Connection connection = DriverManager.getConnection(url, user, password);
                Statement statement = connection.createStatement()) {
            String deleteQuery = "DELETE FROM course";
            statement.executeUpdate(deleteQuery);

            deleteQuery = "DELETE FROM student";
            statement.executeUpdate(deleteQuery);

            deleteQuery = "DELETE FROM teacher";
            statement.executeUpdate(deleteQuery);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        MockitoAnnotations.openMocks(this);
    }

    // Helper classes to create Objects
    Teacher getTeacherObject(Integer id, String name, int experience) {
        Teacher teacher = new Teacher();
        if (id != null) {
            teacher.setTeacherId(id.intValue());
        }
        teacher.setFullName(name);
        teacher.setContactNumber("9876543210");
        teacher.setEmail("john@gmail.com");
        teacher.setSubject("English");
        teacher.setYearsOfExperience(experience);
        return teacher;
    }

    Student getStudentObject(Integer id, String studentName) throws ParseException {
        Student student = new Student();
        if (id != null) {
            student.setStudentId(id.intValue());
        }
        student.setFullName(studentName);
        student.setContactNumber("9876543210");
        student.setEmail("mary@gmail.com");
        student.setDateOfBirth(new SimpleDateFormat("yyyy-MM-dd").parse("1985-06-15"));
        return student;
    }

    Course getCourseObject(Integer id, Teacher teacher, String name) {
        Course course = new Course();
        if (id != null) {
            course.setCourseId(id);
        }
        setDynamicProperty(course, "teacher", teacher);
        course.setCourseName(name);
        course.setDescription("testing desc");
        return course;
    }

    public void setDynamicProperty(Object entity, String propertyName, Object value) {
        try {
            Field field = entity.getClass().getDeclaredField(propertyName);
            field.setAccessible(true);
            field.set(entity, value);
        } catch (Exception e) {
            // Handle exception
        }
    }

    @Test
    void testGetAllStudent_Day13() throws Exception {
        StudentService studentService = new StudentServiceImplJpa(studentRepository);
        Student students1 = getStudentObject(null, "Dhoni");
        Student students2 = getStudentObject(null, "Virat");
        studentService.addStudent(students1);
        studentService.addStudent(students2);

        List<Student> result = studentService.getAllStudents();

        assertNotNull(result);
        assertEquals(2, result.size());
    }

    @Test
    void testGetAllStudentsSortedByName_Day13() throws Exception {
        StudentService studentService = new StudentServiceImplJpa(studentRepository);
        Student students1 = getStudentObject(null, "Dhoni");
        Student students2 = getStudentObject(null, "Virat");
        Student students3 = getStudentObject(null, "Warner");
        studentService.addStudent(students1);
        studentService.addStudent(students2);
        studentService.addStudent(students3);

        List<Student> sortedStudent = studentService.getAllStudentSortedByName();

        assertEquals(sortedStudent.get(0).getFullName(), students1.getFullName());
    }

    @Test
    void testUpdateStudentController_Day13() throws Exception {
        StudentService studentService = new StudentServiceImplJpa(studentRepository);
        Student students1 = getStudentObject(null, "Dhoni");
        int studentId = studentService.addStudent(students1);
        students1.setStudentId(studentId);

        students1.setFullName("Smith");
        mockMvc.perform(put("/student/" + studentId)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(students1)))
                .andExpect(status().isOk());
        Student updatedStudent = studentService.getStudentById(studentId);
        assertEquals("Smith", updatedStudent.getFullName());
    }

    @Test
    void testDeleteStudentController_Day13() throws Exception {
        StudentService studentService = new StudentServiceImplJpa(studentRepository);

        Student students1 = getStudentObject(null, "Dhoni");
        int studentId = studentService.addStudent(students1);

        mockMvc.perform(delete("/student/" + studentId).contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNoContent());
        assertNull(studentService.getStudentById(studentId));
    }

}
