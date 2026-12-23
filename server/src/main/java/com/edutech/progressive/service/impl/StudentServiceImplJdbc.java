package com.edutech.progressive.service.impl;


import java.sql.SQLException;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import com.edutech.progressive.dao.StudentDAO;
import com.edutech.progressive.entity.Student;
import com.edutech.progressive.service.StudentService;

public class StudentServiceImplJdbc  implements StudentService {
     private StudentDAO studentDAO;


    public StudentServiceImplJdbc(StudentDAO studentDAO) {
        this.studentDAO = studentDAO;
    }



    @Override
    public List<Student> getAllStudents() throws Exception {
          try{
           return studentDAO.getAllStudents();
        }
        catch(SQLException e){
            throw new Exception("Error while retriving the records");
        }
        
    }

        

    @Override
    public Integer addStudent(Student student) throws Exception {
        try{
           return studentDAO.addStudent(student);
        }
        catch(SQLException e){
            throw new Exception("Error while adding the records");
        }
    }

    @Override
    public List<Student> getAllStudentSortedByName() throws Exception {
       try{
          List<Student> studentlist = studentDAO.getAllStudents();
          Collections.sort(studentlist,Comparator.comparing(Student::getFullName));
          return studentlist;
        }
        catch(SQLException e){
            throw new Exception("Error while adding the records");
        }
    }

    public  void updateStudent(Student student) throws Exception {
         try{
            studentDAO.updateStudent(student);
        }
        catch(SQLException e){
            throw new Exception("Error while updating the records");
        }

    }
 
    public void deleteStudent(int studentId) throws Exception{
         try{
            studentDAO.deleteStudent(studentId);
        }
        catch(SQLException e){
            throw new Exception("Error while delete the record");
        }

    }
 
    public Student getStudentById(int studentId)throws Exception {

         try{
           return studentDAO.getStudentById(studentId);
        }
        catch(SQLException e){
            throw new Exception("Error while getting the records");
        }

    }


   

 
}
 