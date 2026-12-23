package com.edutech.progressive.dao;

import java.sql.Statement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.edutech.progressive.config.DatabaseConnectionManager;
import com.edutech.progressive.entity.Teacher;


public class TeacherDAOImpl implements  TeacherDAO{
    private Connection connection;


    public TeacherDAOImpl(Connection connection) {
        this.connection = connection;
    }

    @Override
    public int addTeacher(Teacher teacher) throws SQLException {

        String sql = "INSERT INTO teacher full_name,subject,contact_Number,email,year_of_experience values(?,?,?,?,?)";
        try(PreparedStatement stmt = connection.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS)){
            stmt.setString(1,teacher.getFullName());
            stmt.setString(2,teacher.getSubject());
            stmt.setString(3,teacher.getContactNumber());
            stmt.setString(4,teacher.getEmail());
            stmt.setInt(5,teacher.getYearsOfExperience());
            int res = stmt.executeUpdate();
            if(res>0){
                ResultSet resultSet = stmt.getGeneratedKeys();
                if(resultSet.next()){
                    int generatedKey = resultSet.getInt(0);
                    teacher.setTeacherId(generatedKey);
                    return generatedKey;
                }   
            }
            return -1;
        }
        
    }

    @Override
    public Teacher getTeacherById(int teacherId) throws SQLException {
        String sql = "SELECT teacher_id,full_name,subject,contact_Number,email,year_of_experience FROM teacher WHERE teacher_id=? ";
        try(PreparedStatement stmt = connection.prepareStatement(sql)){
            stmt.setInt(0, teacherId);
            ResultSet resultSet = stmt.executeQuery();
            if(resultSet.next()){
                return mapToTeacher(resultSet);
            }
        }
        return null;
        
    }

    @Override
    public void updateTeacher(Teacher teacher) throws SQLException {
        String sql = "Update teacher SET full_name=?,subject=?,contact_Number=?,email=?,year_of_experience=? Where teacher_id=?";
        try(PreparedStatement stmt = connection.prepareStatement(sql)){
            stmt.setString(1,teacher.getFullName());
            stmt.setString(2,teacher.getSubject());
            stmt.setString(3,teacher.getContactNumber());
            stmt.setString(4,teacher.getEmail());
            stmt.setInt(5,teacher.getYearsOfExperience());
            stmt.setInt(6, teacher.getTeacherId());
            stmt.executeUpdate();
            
            }
    }

    @Override
    public void deleteTeacher(int teacherId) throws SQLException {

        String sql = "DELETE FROM teacher  Where teacher_id=?";
        try(PreparedStatement stmt = connection.prepareStatement(sql)){
            stmt.setInt(1, teacherId);
            stmt.executeUpdate();
            
            }
    }

    @Override
    public List<Teacher> getAllTeachers() throws SQLException {
       String sql = "SELECT teacher_id,full_name,subject,contact_Number,email,year_of_experience FROM teacher";
       List< Teacher> teacherList = new ArrayList<>();       
       try(PreparedStatement stmt = connection.prepareStatement(sql)){
            ResultSet resultSet = stmt.executeQuery();
            while(resultSet.next()){
                teacherList.add(mapToTeacher(resultSet));
            }
        }
        return teacherList;
    }

    private Teacher mapToTeacher(ResultSet resultSet) throws SQLException{
        Teacher teacher=null;

        int teacherId = resultSet.getInt("teacher_id");
        String fullName = resultSet.getString("fullName");
        String subject = resultSet.getString("subject");
        String contactNumber = resultSet.getString("contactNumber");
        String email = resultSet.getString("email");
        int year_of_experience = resultSet.getInt("year_of_experience");

        teacher = new Teacher(teacherId, fullName, subject, contactNumber, email, year_of_experience);
        return teacher;
    }
   

}
