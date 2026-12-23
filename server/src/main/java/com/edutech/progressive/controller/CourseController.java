package com.edutech.progressive.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

import com.edutech.progressive.entity.Course;
import com.edutech.progressive.service.impl.CourseServiceImplJpa;

@RestController
@RequestMapping("/course")
public class CourseController {

    private final CourseServiceImplJpa courseService;

    public CourseController(CourseServiceImplJpa courseService) {
        this.courseService = courseService;
    }

    // GET /course
    @GetMapping
    public List<Course> getAllCourses() throws Exception {

        return courseService.getAllCourses();
    }

    // GET /course/{courseId}
    @GetMapping("/{courseId}")
    public Course getCourseById(
            @PathVariable int courseId) throws Exception {

        return courseService.getCourseById(courseId);
    }

    // POST /course
    @PostMapping
    public ResponseEntity<Integer> addCourse(
            @RequestBody Course course) throws Exception {

        Integer courseId = courseService.addCourse(course);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(courseId);
    }

    // PUT /course/{courseId}
    @PutMapping("/{courseId}")
    public void updateCourse(
            @PathVariable int courseId,
            @RequestBody Course course) throws Exception {

        course.setCourseId(courseId);

        courseService.updateCourse(course);
    }

    // DELETE /course/{courseId}
    @DeleteMapping("/{courseId}")
    public void deleteCourse(
            @PathVariable int courseId) throws Exception {

        courseService.deleteCourse(courseId);
    }

    // GET /course/teacher/{teacherId}
    @GetMapping("/teacher/{teacherId}")
    public List<Course> getAllCourseByTeacherId(
            @PathVariable int teacherId) {

        return courseService.getAllCourseByTeacherId(teacherId);
    }
}