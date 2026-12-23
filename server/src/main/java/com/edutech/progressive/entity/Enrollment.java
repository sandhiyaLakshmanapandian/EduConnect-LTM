package com.edutech.progressive.entity;

import java.util.Date;
import java.util.List;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;


@Entity
public class Enrollment {

    @Id 
    @GeneratedValue 
    private int enrollmentId;

    @ManyToOne
    @JoinColumn(name = "student_id")
    private Student student;

    
    @ManyToOne
    @JoinColumn(name = "course_id")
    private Course course;
    private Date enrollmentDate;


    public Enrollment(int enrollmentId, Student student, Course course, Date enrollmentDate) {
        this.enrollmentId = enrollmentId;
        this.student = student;
        this.course = course;
        this.enrollmentDate = enrollmentDate;
    }


    public Enrollment() {
    }


    public Enrollment(Student student, Course course, Date enrollmentDate) {
        this.student = student;
        this.course = course;
        this.enrollmentDate = enrollmentDate;
    }


    public int getEnrollmentId() {
        return enrollmentId;
    }


    public void setEnrollmentId(int enrollmentId) {
        this.enrollmentId = enrollmentId;
    }


    public Student getStudent() {
        return student;
    }


    public void setStudent(Student student) {
        this.student = student;
    }


    public Course getCourse() {
        return course;
    }


    public void setCourse(Course course) {
        this.course = course;
    }


    public Date getEnrollmentDate() {
        return enrollmentDate;
    }


    public void setEnrollmentDate(Date enrollmentDate) {
        this.enrollmentDate = enrollmentDate;
    }

    



}