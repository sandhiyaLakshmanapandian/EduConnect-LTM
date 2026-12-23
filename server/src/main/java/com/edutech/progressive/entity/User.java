package com.edutech.progressive.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

@Entity
@Table(name = "user")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id")
    private int userId;

    @Column(name = "username", nullable = false,
            unique = true, length = 100)
    private String username;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @Column(name = "password", nullable = false, length = 255)
    private String password;

    @Column(name = "role", nullable = false, length = 255)
    private String role;

    @Column(name = "reference_id")
    private Integer referenceId;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "reference_id",
            referencedColumnName = "studentId",
            insertable = false,
            updatable = false)
    private Student student;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "reference_id",
            referencedColumnName = "teacherId",
            insertable = false,
            updatable = false)
    private Teacher teacher;

    public User() {
    }

    public User(
            int userId,
            String username,
            String password,
            String role,
            Student student,
            Teacher teacher) {

        this.userId = userId;
        this.username = username;
        this.password = password;
        this.role = role;
        this.student = student;
        this.teacher = teacher;

        if ("STUDENT".equals(role) && student != null) {
            this.referenceId = student.getStudentId();
        } else if ("TEACHER".equals(role) && teacher != null) {
            this.referenceId = teacher.getTeacherId();
        }
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    @JsonIgnore
    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public Integer getReferenceId() {
        return referenceId;
    }

    public void setReferenceId(Integer referenceId) {
        this.referenceId = referenceId;
    }

    @JsonIgnore
    public Student getStudent() {
        return "STUDENT".equals(role) ? student : null;
    }

    public void setStudent(Student student) {
        this.student = student;

        if (student != null) {
            this.referenceId = student.getStudentId();
        }
    }

    @JsonIgnore
    public Teacher getTeacher() {
        return "TEACHER".equals(role) ? teacher : null;
    }

    public void setTeacher(Teacher teacher) {
        this.teacher = teacher;

        if (teacher != null) {
            this.referenceId = teacher.getTeacherId();
        }
    }
}