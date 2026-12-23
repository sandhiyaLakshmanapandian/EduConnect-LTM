package com.edutech.progressive.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.edutech.progressive.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {

    User findByUsername(String username);
    User findByTeacher_TeacherId(int teacherId);
    User findByStudent_StudentId(int studentId);
    void deleteByTeacher_TeacherId(int teacherId);
    void deleteByStudent_StudentId(int studentId);

    boolean existsByUsername(String username);

}