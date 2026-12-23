package com.edutech.progressive.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.edutech.progressive.entity.Course;

@Repository 
public interface CourseRepository extends  JpaRepository<Course,Integer>{

    List<Course> findCourseByTeacherId(int teacherId);
    public Course findByCourseId(int courseId);
    public Optional<Course> findByCourseName(String course);
    public List<Course> findAllByTeacherId(int courseId);
    public void deleteByTeacherId(int teacherId);
}
