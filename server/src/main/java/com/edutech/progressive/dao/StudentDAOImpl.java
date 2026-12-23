package com.edutech.progressive.dao;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.sql.Date;

import com.edutech.progressive.config.DatabaseConnectionManager;

import com.edutech.progressive.entity.Student;

public class StudentDAOImpl implements StudentDAO {

    private Connection connection;

    @Override
    public int addStudent(Student student) throws SQLException {
       String sql = "INSERT INTO Student (full_name,date_of_birth,contact_number,email,address) values(?,?,?,?,?)";
       try(PreparedStatement stmt = connection.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS)){
        stmt.setString(1,student.getFullName());
        stmt.setDate(2, new java.sql.Date(student.getDateOfBirth().getTime()));
        stmt.setString(3, student.getContactNumber());
        stmt.setString(4, student.getEmail());
        stmt.setString(5,student.getAddress());
        int res = stmt.executeUpdate();
        if(res>0){
            ResultSet resultset = stmt.getGeneratedKeys();
            if(resultset.next()){
              int generatedId = resultset.getInt(0);
              student.setStudentId(generatedId);
              return generatedId;

            }
        }
       }
       return -1;

    }

    @Override
    public Student getStudentById(int studentId) throws SQLException {

        String sql = " SELECT student_id,full_name,date_of_birth,contact_number,email,address FROM Student WHERE student_id = ?";
        try(PreparedStatement stmt = connection.prepareStatement(sql)){
            stmt.setInt(1,studentId);
            ResultSet resultSet = stmt.executeQuery();
            if(resultSet.next()){
                return mapToStudent(resultSet);
            }
        }
        return null;
    }

    @Override
    public void updateStudent(Student student) throws SQLException {
        String sql = " UPDATE Student SET full_name = ?,date_of_birth =?,contact_number=?,email=?,address=? WHERE student_id = ?";
         try(PreparedStatement stmt = connection.prepareStatement(sql)){
             stmt.setString(1,student.getFullName());
             stmt.setDate(2,new java.sql.Date(student.getDateOfBirth().getTime()));
             stmt.setString(3, student.getContactNumber());
             stmt.setString(4, student.getEmail());
             stmt.setString(5,student.getAddress());
            stmt.setInt(1,student.getStudentId());
            stmt.executeUpdate();
            
        }
    }

    @Override
    public void deleteStudent(int studentId) throws SQLException {

        String sql = " DELETE FROM Student WHERE student_id = ?";
         try(PreparedStatement stmt = connection.prepareStatement(sql)){
            stmt.setInt(1,studentId);
            stmt.executeUpdate();
            
        }
        
        
       
        
    }

    @Override
    public List<Student> getAllStudents() throws SQLException {
        String sql = " SELECT student_id,full_name,date_of_birth,contact_number,email,address";
        List<Student> studentList = new ArrayList<>();
        try(PreparedStatement stmt = connection.prepareStatement(sql)){
            ResultSet resultSet = stmt.executeQuery();
            while(resultSet.next()){
                studentList.add(mapToStudent(resultSet));
            }
        }
        return studentList;
    }

    private Student mapToStudent(ResultSet resultSet) throws SQLException{
        Student student = null;

        int studentId = resultSet.getInt("student_id");
        String fullName = resultSet.getString("full_name");
        Date date_of_birth = resultSet.getDate("date_of_birth");
        String contactNumber = resultSet.getString("contact_number");
        String email = resultSet.getString("email");
        String address = resultSet.getString("address");

        student = new Student(studentId, fullName,new java.util.Date(date_of_birth.getTime()), contactNumber, email, address);
        return student;

    }

}