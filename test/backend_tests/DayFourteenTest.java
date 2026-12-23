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
public class DayFourteenTest {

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

    // Day - 14 Test cases

    @Test
    public void testAddTeacherController_Day14() throws Exception {
        Teacher teacher = getTeacherObject(1, "John", 10);

        mockMvc.perform(post("/teacher")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(teacher)))
                .andExpect(status().isCreated());
        List<Teacher> teachers = teacherRepository.findAll();
        assertEquals(1, teachers.size());
        assertEquals("John", teachers.get(0).getFullName());
    }

    @Test
    public void testUpdateTeacherController_Day14() throws Exception {
        Teacher teacher = getTeacherObject(1, "John", 10);
        teacher = teacherRepository.save(teacher);

        teacher.setFullName("John Keats");

        mockMvc.perform(put("/teacher/" + teacher.getTeacherId())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(teacher)))
                .andExpect(status().isOk());

        Teacher teacherUpdated = teacherRepository.findById(teacher.getTeacherId()).get();
        assertEquals(teacherUpdated.getFullName(), teacher.getFullName());
    }

    @Test
    public void testDeleteTeacherController_Day14() throws Exception {
        TeacherService teacherService = new TeacherServiceImplJpa(teacherRepository);
        Teacher teacher1 = getTeacherObject(1, "John", 10);
        teacher1.setTeacherId(teacherService.addTeacher(teacher1));

        mockMvc.perform(delete("/teacher/" + teacher1.getTeacherId()))
                .andExpect(status().isNoContent());
    }

    @Test
    void testGetAllTeacher_Day14() throws Exception {
        TeacherService teacherService = new TeacherServiceImplJpa(teacherRepository);
        Teacher teacher1 = getTeacherObject(1, "John", 10);
        Teacher teacher2 = getTeacherObject(null, "Mary", 5);
        teacherService.addTeacher(teacher1);
        teacherService.addTeacher(teacher2);

        List<Teacher> result = teacherService.getAllTeachers();

        assertEquals(2, result.size());
    }

    @Test
    void testGetTeacherById_Day14() throws Exception {
        TeacherService teacherService = new TeacherServiceImplJpa(teacherRepository);

        Teacher teacher1 = getTeacherObject(null, "John", 10);
        int id = teacherService.addTeacher(teacher1);

        Teacher result = teacherService.getTeacherById(id);

        assertEquals(result.getTeacherId(), id);
        assertEquals("John", result.getFullName());
    }

}