package com.edutech.progressive.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import com.edutech.progressive.service.EnrollmentService;
import com.edutech.progressive.entity.Enrollment;
import com.edutech.progressive.repository.EnrollmentRepository;

@Service 
public class EnrollmentServiceImpl implements EnrollmentService{

    private EnrollmentRepository enrollmentRepository;

    


    public EnrollmentServiceImpl(EnrollmentRepository enrollmentRepository) {
      this.enrollmentRepository = enrollmentRepository;
   }

    @Override
    public List<Enrollment> getAllEnrollments() {
       return enrollmentRepository.findAll();
    }

    @Override
    public int createEnrollment(Enrollment enrollment) {
       
       Enrollment enrollmentToAdd = enrollmentRepository.save(enrollment);
       return enrollmentToAdd.getEnrollmentId();
       
       
    }

    @Override
    public void updateEnrollment(Enrollment enrollment) {

          Enrollment enrollmentToUpdate = enrollmentRepository.findById(enrollment.getEnrollmentId()).orElseThrow(()-> new RuntimeException());

          enrollmentToUpdate.setStudent(enrollment.getStudent());
          enrollmentToUpdate.setEnrollmentDate(enrollment.getEnrollmentDate());
          enrollmentToUpdate.setCourse(enrollment.getCourse());

    }

    @Override
    public Enrollment getEnrollmentById(int enrollmentId) {
       Enrollment enrollment = enrollmentRepository.findById(enrollmentId).orElseThrow(()->new RuntimeException());
       return enrollment;
    }

    @Override
    public List<Enrollment> getAllEnrollmentsByStudent(int studentId) {    

          List<Enrollment> enrollmentList = enrollmentRepository.findAllByStudent_StudentId(studentId);
          if(enrollmentList.isEmpty()){
            throw new RuntimeException();
          }
          return enrollmentList;
        
    }

    @Override
    public List<Enrollment> getAllEnrollmentsByCourse(int courseId) {
        
         List<Enrollment> enrollmentList = enrollmentRepository.findAllByCourse_CourseId(courseId);
          if(enrollmentList.isEmpty()){
            throw new RuntimeException();
          }
          return enrollmentList;
        
    }


    }



    

