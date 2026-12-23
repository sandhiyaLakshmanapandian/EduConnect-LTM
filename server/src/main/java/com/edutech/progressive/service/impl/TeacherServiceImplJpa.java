package com.edutech.progressive.service.impl;
 
 
import java.util.List;
import java.util.Optional;
import java.util.Collections;

import java.util.Comparator;
 
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;
 
import com.edutech.progressive.entity.Teacher;
import com.edutech.progressive.exception.TeacherAlreadyExistsException;
import com.edutech.progressive.entity.Course;
 
import com.edutech.progressive.repository.TeacherRepository;

import com.edutech.progressive.repository.CourseRepository;
 
import com.edutech.progressive.service.TeacherService;
 
@Service

public class TeacherServiceImplJpa implements TeacherService {
 
    private TeacherRepository teacherRepository;
 
    private CourseRepository courseRepository;
 
    @Autowired 

    public TeacherServiceImplJpa(

            TeacherRepository teacherRepository,

            CourseRepository courseRepository) {
 
        this.teacherRepository = teacherRepository;

        this.courseRepository = courseRepository;

    }
 
    // Constructor for existing Day 14 tests

    public TeacherServiceImplJpa(TeacherRepository teacherRepository) {
 
        this.teacherRepository = teacherRepository;

    }
 
    // Get all teachers

    @Override

    public List<Teacher> getAllTeachers() {
 
        return teacherRepository.findAll();

    }
 
    // Add teacher

    @Override

    public Integer addTeacher(Teacher teacher)  {

 
        Optional<Teacher> savedTeacher = teacherRepository.findByFullName(teacher.getFullName());

        if(savedTeacher.isPresent()){
            throw new TeacherAlreadyExistsException("Teacher already found");
        }
        
        teacherRepository.save(teacher);
 
        return teacher.getTeacherId();

    }
 
    // Sort teachers by years of experience

    @Override

    public List<Teacher> getTeacherSortedByExperience() {
 
        List<Teacher> teachers = teacherRepository.findAll();
 
        Collections.sort(teachers, new Comparator<Teacher>() {
 
            @Override

            public int compare(Teacher t1, Teacher t2) {
 
                return Integer.compare(

                    t1.getYearsOfExperience(),

                    t2.getYearsOfExperience()

                );

            }

        });
 
        return teachers;

    }
 
    // Update teacher

    @Override

    public void updateTeacher(Teacher teacher) {

    
        Teacher teacherExisted= teacherRepository.findById(teacher.getTeacherId()).orElseThrow(null);

         Teacher teacherExistedByEmail= teacherRepository.findByEmail(teacher.getEmail()).orElseThrow(()->new TeacherAlreadyExistsException("teacher alredy there"));

         teacherRepository.save(teacher);

        

    }
 
    // Delete teacher and associated courses

    @Override

    public void deleteTeacher(int teacherId) {
 
        if (teacherRepository.existsById(teacherId)) {
 
            if (courseRepository != null) {
 
                List<Course> courses =

                        courseRepository.findAllByTeacherId(teacherId);
 
                courseRepository.deleteAll(courses);

            }
 
            teacherRepository.deleteById(teacherId);

        }

    }
 
    // Get teacher by ID

    @Override

    public Teacher getTeacherById(int teacherId)  {
 
        return teacherRepository.findById(teacherId).get();

    }
 
    @Override

    public void emptyArrayList() {

        // TODO Auto-generated method stub

        throw new UnsupportedOperationException("Unimplemented method 'emptyArrayList'");

    }

}
 