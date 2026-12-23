package com.edutech.progressive.controller;

import com.edutech.progressive.entity.Attendance;
import com.edutech.progressive.service.AttendanceService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


@RestController 
@RequestMapping("/attendance")
public class AttendanceController {

    private AttendanceService attendanceService;


    public AttendanceController(AttendanceService attendanceService) {
        this.attendanceService = attendanceService;
    }

    @GetMapping ()

    public ResponseEntity<List<Attendance>> getAllAttendance() {
        return ResponseEntity.status(200).body(attendanceService.getAllAttendance());
       
    }

    @PostMapping ()
    public ResponseEntity<Attendance> createAttendance(@RequestBody Attendance attendance) {
        return ResponseEntity.status(201).body(attendanceService.createAttendance(attendance));
    }
    @DeleteMapping ("/{attendanceId}")

    public ResponseEntity<Integer> deleteAttendance(@PathVariable int attendanceId) {

        attendanceService.deleteAttendance(attendanceId);
        return ResponseEntity.status(204).build();
    }

    @GetMapping ("student/{studentId}")

    public ResponseEntity<List<Attendance>> getAllAttendanceByStudent(@PathVariable int studentId) {

        return ResponseEntity.status(200).body(attendanceService.getAttendanceByStudent(studentId));
    }
    @GetMapping ("course/{courseId}")

    public ResponseEntity<List<Attendance>> getAllAttendanceByCourse(@PathVariable int courseId) {
         return ResponseEntity.status(200).body(attendanceService.getAttendanceByCourse(courseId));
    
    }
}
