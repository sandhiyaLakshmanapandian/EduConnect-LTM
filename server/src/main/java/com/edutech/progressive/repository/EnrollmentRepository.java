package com.edutech.progressive.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.edutech.progressive.entity.Enrollment;

public interface EnrollmentRepository
        extends JpaRepository<Enrollment, Integer> {

    Optional<Enrollment> findByStudent_StudentIdAndCourse_CourseId(
            int studentId, int courseId);

    List<Enrollment> findAllByStudent_StudentId(int studentId);

    List<Enrollment> findAllByCourse_CourseId(int courseId);

    List<Enrollment> findByCourse_CourseId(int courseId);

    void deleteByCourse_CourseId(int courseId);

    void deleteByStudent_StudentId(int studentId);
//    void deleteByTeacher_TeacherId(int teacherId);

}
