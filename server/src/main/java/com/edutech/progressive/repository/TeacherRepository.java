package com.edutech.progressive.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.edutech.progressive.entity.Teacher;

@Repository 
public interface TeacherRepository extends JpaRepository<Teacher,Integer> {


    public Optional<Teacher> findByFullName(String teacherName);
     public Optional<Teacher> findByEmail(String email);

}
