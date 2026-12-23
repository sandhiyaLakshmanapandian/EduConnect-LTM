package com.edutech.progressive.service.impl;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.springframework.stereotype.Service;

import com.edutech.progressive.entity.Student;
import com.edutech.progressive.service.StudentService;


@Service 
public class StudentServiceImplArraylist implements StudentService {

    List<Student> studentList = new ArrayList<>();

    @Override
    public List<Student> getAllStudents() throws Exception {
        return studentList;
       
    }

    @Override
    public Integer addStudent(Student student) throws Exception {

        studentList.add(student);
        return studentList.size();
       
    }

    @Override
    public List<Student> getAllStudentSortedByName() throws Exception {
      
        Collections.sort(studentList);
        return studentList;
    }

    public void emptyArrayList(){
         studentList.clear();
    }

}