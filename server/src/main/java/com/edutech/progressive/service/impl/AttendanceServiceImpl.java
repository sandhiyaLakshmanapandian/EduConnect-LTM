package com.edutech.progressive.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.edutech.progressive.entity.Attendance;
import com.edutech.progressive.repository.AttendanceRepository;
import com.edutech.progressive.service.AttendanceService;


@Service
public class AttendanceServiceImpl implements  AttendanceService {

    private AttendanceRepository attendanceRepository;

    

    public AttendanceServiceImpl(AttendanceRepository attendanceRepository) {
        this.attendanceRepository = attendanceRepository;
    }


    @Override
    public List<Attendance> getAllAttendance(){
       return attendanceRepository.findAll();
    }

    @Override
    public Attendance createAttendance(Attendance attendance) {
        Attendance attendancetOadd = attendanceRepository.save(attendance);
        return attendancetOadd;
    }

    @Override
    public void deleteAttendance(int attendanceId) {

        Attendance attendanceToDelete = attendanceRepository.findById(attendanceId).orElseThrow(null);

        attendanceRepository.delete(attendanceToDelete);

    }

    @Override
    public List<Attendance> getAttendanceByStudent(int studentId) {
        List<Attendance> attendanceByStudnent = attendanceRepository.findByStudent_StudentId(studentId);
        return attendanceByStudnent;

    }

    @Override
    public List<Attendance> getAttendanceByCourse(int courseId) {

        List<Attendance> attendanceByCourse = attendanceRepository.findByCourse_CourseId(courseId);
        return attendanceByCourse;
    }

}