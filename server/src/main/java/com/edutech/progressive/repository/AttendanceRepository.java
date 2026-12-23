package com.edutech.progressive.repository;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.edutech.progressive.entity.Attendance;

public interface AttendanceRepository extends  JpaRepository<Attendance,Integer>{

    public List<Attendance> findByStudent_StudentId(int studentId);
    public List<Attendance> findByCourse_CourseId(int courseId);
    public Optional<Attendance> findByCourse_CourseIdAndStudent_StudentIdAndAttendanceDate(int courseId,int studentId,Date attendanceDate);
    public void deleteByCourse_CourseId(int courseId);
    public void deleteByStudent_StudentId(int studentId);
    public Optional<Attendance> findById(int attendanceId);
    
}
