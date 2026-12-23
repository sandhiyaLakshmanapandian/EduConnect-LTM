package com.edutech.progressive.entity;

import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.ManyToOne;



@Entity
public class Attendance {

    @Id
    @GeneratedValue 
    private int attendanceId;
    @ManyToOne 
    private Course course;
    @ManyToOne 

    private Student student;
    private Date attendanceDate;
    private String status;
    private Date createdAt;


    public Attendance(Course course, Student student, Date attendanceDate, String status) {
        this.course = course;
        this.student = student;
        this.attendanceDate = attendanceDate;
        this.status = status;
    }
    public Attendance() {
    }
    public Attendance(int attendanceId, Course course, Student student, Date attendanceDate, String status,
            Date createdAt) {
        this.attendanceId = attendanceId;
        this.course = course;
        this.student = student;
        this.attendanceDate = attendanceDate;
        this.status = status;
        this.createdAt = createdAt;
    }
    public int getAttendanceId() {
        return attendanceId;
    }
    public void setAttendanceId(int attendanceId) {
        this.attendanceId = attendanceId;
    }
    public Course getCourse() {
        return course;
    }
    public void setCourse(Course course) {
        this.course = course;
    }
    public Student getStudent() {
        return student;
    }
    public void setStudent(Student student) {
        this.student = student;
    }
    public Date getAttendanceDate() {
        return attendanceDate;
    }
    public void setAttendanceDate(Date attendanceDate) {
        this.attendanceDate = attendanceDate;
    }
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
    public Date getCreatedAt() {
        return createdAt;
    }
    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    

}