package com.edutech.progressive.service.impl;

import java.sql.SQLException;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import com.edutech.progressive.dao.TeacherDAO;
import com.edutech.progressive.entity.Teacher;
import com.edutech.progressive.service.TeacherService;

public class TeacherServiceImplJdbc implements TeacherService  {

    private TeacherDAO teacherDAO ;

    public TeacherServiceImplJdbc(TeacherDAO teacherDAO) {
        this.teacherDAO = teacherDAO;
    }

    @Override
    public List<Teacher> getAllTeachers() throws Exception {
        try{
            return teacherDAO.getAllTeachers();
        }
        catch(SQLException e){
            throw new RuntimeException("Error while adding the teacher Record");
        }
    }

    @Override
    public Integer addTeacher(Teacher teacher){
        try{
            return teacherDAO.addTeacher(teacher);
        }
        catch(SQLException e){
            throw new RuntimeException("Error while deleting the teacher Record");
        }
    }    

    @Override
    public List<Teacher> getTeacherSortedByExperience() {
        try{
            List<Teacher> teacherList =  teacherDAO.getAllTeachers();
            Collections.sort(teacherList,Comparator.comparing(Teacher::getYearsOfExperience));
            return teacherList;
        }
       catch(SQLException e){
        throw new RuntimeException("Error while getting the teacher Record");
       }
    }

     public void updateTeacher(Teacher teacher)  { 
        try{
            teacherDAO.updateTeacher(teacher);
        }
       catch(SQLException e){
        throw new RuntimeException("Error while updating the teacher Record");
       }     
     }

     public void deleteTeacher(int teacherId) { 
        try{
            teacherDAO.deleteTeacher(teacherId);
        }
        catch(SQLException e){
            throw new RuntimeException("Error while deleting the teacher Resord");
        }
     }

    public Teacher getTeacherById(int teacherId) { 
        try{
            return teacherDAO.getTeacherById(teacherId);
            }
        catch(SQLException e){
            throw new RuntimeException("Error while getting the teacher Record");
        }
      }

    //Do not implement these methods in TeacherServiceImplArraylist.java and TeacherServiceImplJdbc.java class
    //Do not implement in TeacherServiceImplJpa.java until Day-13
   // default public void modifyTeacherDetails(TeacherDTO teacherDTO) { }


}