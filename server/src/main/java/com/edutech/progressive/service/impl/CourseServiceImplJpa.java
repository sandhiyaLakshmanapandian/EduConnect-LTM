package com.edutech.progressive.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.edutech.progressive.entity.Course;

import com.edutech.progressive.exception.CourseAlreadyExistsException;
import com.edutech.progressive.exception.CourseNotFoundException;

import com.edutech.progressive.repository.AttendanceRepository;
import com.edutech.progressive.repository.CourseRepository;
import com.edutech.progressive.repository.EnrollmentRepository;

import com.edutech.progressive.service.CourseService;

@Service
public class CourseServiceImplJpa implements CourseService {

    private final CourseRepository courseRepository;

    private final EnrollmentRepository enrollmentRepository;

    private final AttendanceRepository attendanceRepository;

    public CourseServiceImplJpa(
            CourseRepository courseRepository,
            EnrollmentRepository enrollmentRepository,
            AttendanceRepository attendanceRepository) {

        this.courseRepository = courseRepository;
        this.enrollmentRepository = enrollmentRepository;
        this.attendanceRepository = attendanceRepository;
    }

    // Get all courses
    @Override
    public List<Course> getAllCourses() {

        return courseRepository.findAll();
    }

    // Get course by ID
    @Override
    public Course getCourseById(int courseId) {

        return courseRepository.findById(courseId)
                .orElseThrow(() ->
                        new CourseNotFoundException(
                                "Course not found"));
    }

    // Add a new course
    @Override
    public Integer addCourse(Course course) {

        Optional<Course> existingCourse =
                courseRepository.findByCourseName(
                        course.getCourseName());

        if (existingCourse.isPresent()) {

            throw new CourseAlreadyExistsException(
                    "Course already exists. Try another name");
        }

        Course savedCourse = courseRepository.save(course);

        return savedCourse.getCourseId();
    }

    // Update an existing course
    @Override
    public void updateCourse(Course course) {

        Optional<Course> existingCourse =
                courseRepository.findById(
                        course.getCourseId());

        if (!existingCourse.isPresent()) {

            throw new CourseNotFoundException(
                    "Course not found");
        }

        Optional<Course> duplicateCourse =
                courseRepository.findByCourseName(
                        course.getCourseName());

        if (duplicateCourse.isPresent()
                && duplicateCourse.get().getCourseId()
                        != course.getCourseId()) {

            throw new CourseAlreadyExistsException(
                    "Course already exists. Try another name");
        }

        courseRepository.save(course);
    }

    // Delete course and associated records
    @Override
    @Transactional
    public void deleteCourse(int courseId) {

        Optional<Course> existingCourse =
                courseRepository.findById(courseId);

        if (!existingCourse.isPresent()) {

            throw new CourseNotFoundException(
                    "Course not found");
        }

        // Delete attendance records associated with the course
        attendanceRepository.deleteByCourse_CourseId(courseId);

        // Delete enrollment records associated with the course
        enrollmentRepository.deleteByCourse_CourseId(courseId);

        // Delete the course
        courseRepository.deleteById(courseId);
    }

    // Get courses assigned to a teacher
    public List<Course> getAllCourseByTeacherId(int teacherId) {

        return courseRepository.findCourseByTeacherId(teacherId);
    }
}