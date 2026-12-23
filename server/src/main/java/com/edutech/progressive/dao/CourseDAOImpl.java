package com.edutech.progressive.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.edutech.progressive.config.DatabaseConnectionManager;
import com.edutech.progressive.entity.Course;



public class CourseDAOImpl implements  CourseDAO{

    private Connection connection;

    CourseDAOImpl(Connection conn) throws SQLException{
       connection = DatabaseConnectionManager.getConnection();

    }

    @Override
    public int addCourse(Course course) throws SQLException {
             String sql = "INSERT INTO course (course_name,description,teacher_id) values(?,?,?,)";
            try(PreparedStatement stmt = connection.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS)){
             stmt.setString(0, course.getCourseName());
             stmt.setString(1, course.getDescription());
             stmt.setInt(2, course.getTeacherId());
             int res = stmt.executeUpdate();
             if(res>0){
                ResultSet resultset = stmt.getGeneratedKeys();
                if(resultset.next()){
                    int generatedId=resultset.getInt(0);
                    course.setCourseId(generatedId);
                    return  generatedId;
                }
                
             }
             return -1;

        }

    }

    @Override
    public Course getCourseById(int courseId) throws SQLException {
        String sql = " SELECT course_id,course_name,description,teacher_id FROM course WHERE course_id =?";
         try(PreparedStatement stmt = connection.prepareStatement(sql)){
             stmt.setInt(1,courseId);
             ResultSet resultset = stmt.executeQuery();
             if(resultset.next()){
                return mapToCourse(resultset);
             }
        }
        return  null;

    }

    @Override
    public void updateCourse(Course course) throws SQLException {
       String sql = "UPDATE course SET course_name =?,description=? ,teacher_id =? WHERE course_id=? ";

       try(PreparedStatement stmt = connection.prepareStatement(sql)){
        stmt.setString(1,course.getCourseName());
        stmt.setString(2,course.getDescription());
        stmt.setInt(3, course.getTeacherId());
        stmt.setInt(4, course.getCourseId());
        stmt.executeQuery();
       }
    }

    @Override
    public void deleteCourse(int courseId) throws SQLException {
        String sql = "DELETE FROM course  WHERE course_id=? ";

       try(PreparedStatement stmt = connection.prepareStatement(sql)){
        stmt.setInt(1, courseId);
        stmt.executeQuery();
       }
    }

    @Override
    public List<Course> getAllCourses() throws SQLException {

         String sql = " SELECT course_id,course_name,description,teacher_id FROM course";
         List<Course> courseList = new ArrayList<>();
         try(PreparedStatement stmt = connection.prepareStatement(sql)){
             ResultSet resultset = stmt.executeQuery();
             while (resultset.next()) {
                courseList.add(mapToCourse(resultset));
             }
             
        }
        return  courseList;

    }
        

    private Course mapToCourse(ResultSet resultSet) throws SQLException{
        Course course = null ;

        int courseId = resultSet.getInt("course_id");
        String course_name = resultSet.getString("course_name");
        String description = resultSet.getString("description");
        int teacher_id = resultSet.getInt("teacher_id");
        
        course = new Course(courseId,course_name,description,teacher_id);
        return course;
    }
    
   
}
