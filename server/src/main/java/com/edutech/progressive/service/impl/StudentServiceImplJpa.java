package com.edutech.progressive.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.edutech.progressive.dto.StudentDTO;
import com.edutech.progressive.entity.Student;
import com.edutech.progressive.exception.CourseNotFoundException;
import com.edutech.progressive.exception.StudentAlreadyExistsException;
import com.edutech.progressive.repository.AttendanceRepository;
import com.edutech.progressive.repository.CourseRepository;
import com.edutech.progressive.repository.EnrollmentRepository;
import com.edutech.progressive.repository.StudentRepository;
import com.edutech.progressive.service.StudentService;

@Service 
public class StudentServiceImplJpa implements StudentService {

    private StudentRepository studentRepository;
    private AttendanceRepository attendanceRepository;
    private EnrollmentRepository enrollmentRepository;


    @Autowired 
    public StudentServiceImplJpa(StudentRepository studentRepository, AttendanceRepository attendanceRepository,
            EnrollmentRepository enrollmentRepository) {
        this.studentRepository = studentRepository;
        this.attendanceRepository = attendanceRepository;
        this.enrollmentRepository = enrollmentRepository;
    }

    
    @Override
    public List<Student> getAllStudents() throws Exception {
       return studentRepository.findAll();  
    }

  
    @Override
    public Integer addStudent(Student student) throws Exception {
      Optional<Student> addedStudent = studentRepository.findByEmail(student.getEmail());
       if(addedStudent.isPresent()){
        throw new StudentAlreadyExistsException("Student alresy exist");
       }
       studentRepository.save(student);
        return student.getStudentId();
    }

    @Override
    public List<Student> getAllStudentSortedByName() throws Exception {

        return studentRepository.findAll(Sort.by(Sort.Direction.ASC,"full_name"));
    }

    public  void updateStudent(Student student) throws Exception {

        if(student == null){
            throw new RuntimeException();
        }

        Student stu = studentRepository.findByEmail(student.getEmail())
    .orElseThrow(() -> new CourseNotFoundException("Student not found"));
    stu.setAddress(student.getAddress());
    stu.setContactNumber(student.getContactNumber());
    stu.setDateOfBirth(student.getDateOfBirth());
    stu.setEmail(student.getEmail());
    stu.setFullName(student.getFullName());

    studentRepository.save(stu);

    }
 
    public void deleteStudent(int studentId) throws Exception{
        studentRepository.deleteById(studentId);
    }
 
    public Student getStudentById(int studentId)throws Exception {
        return studentRepository.findById(studentId).get();

    }
 
    //Do not implement these methods in StudentServiceImplArraylist.java and StudentServiceImplJdbc.java class

    //Do not implement in StudentServiceImplJpa.java until Day-13

    public void modifyStudentDetails(StudentDTO studentDTO) {
        Student obj = new Student();
        obj.setFullName(studentDTO.getFullName());
        obj.setAddress(studentDTO.getAddress());
        obj.setContactNumber(studentDTO.getContactNumber());
        obj.setDateOfBirth(studentDTO.getDateOfBirth());
        obj.setEmail(studentDTO.getEmail());
        studentRepository.save(obj);
    }
}