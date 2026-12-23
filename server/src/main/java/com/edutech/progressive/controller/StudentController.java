package com.edutech.progressive.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.edutech.progressive.entity.Student;
import com.edutech.progressive.service.StudentService;
import com.edutech.progressive.service.impl.StudentServiceImplArraylist;
import com.edutech.progressive.service.impl.StudentServiceImplJpa;

@RestController
@RequestMapping ("/student") 
public class StudentController {

    private StudentServiceImplJpa studentServiceImplJpa;
    private StudentServiceImplArraylist studentServiceImplArraylist;

    public StudentController(StudentServiceImplJpa studentServiceImplJpa,StudentServiceImplArraylist studentServiceImplArraylist) {
       this. studentServiceImplJpa = studentServiceImplJpa;
       this. studentServiceImplArraylist = studentServiceImplArraylist;
    }

    @GetMapping ()
    public ResponseEntity<List<Student>> getAllStudents(int studentId){
        try{
            return  ResponseEntity.status(200).body(studentServiceImplJpa.getAllStudents());
        }
        catch(Exception e){
             return  ResponseEntity.status(404).build();

        }
    }
    @GetMapping ("/{studentId}")
    public ResponseEntity<Student> getStudentById(@PathVariable  int studentId){
         try{
            return  ResponseEntity.status(200).body(studentServiceImplJpa.getStudentById(studentId));
        }
        catch(Exception e){
             return  ResponseEntity.status(404).build();

        }
    }
    @PostMapping ()
    public ResponseEntity<Integer> addStudent(@RequestBody  Student student){
         try{
            return  ResponseEntity.status(200).body(studentServiceImplJpa.addStudent(student));
        }
        catch(Exception e){
             return  ResponseEntity.status(404).build();

        }
    }
    @PutMapping ("/{studentId}")
    public ResponseEntity<Void> updateStudent(@PathVariable int studentId,@RequestBody  Student student){
         try{
            studentServiceImplJpa.updateStudent(student);
            return  ResponseEntity.status(200).build();
        }
        catch(Exception e){
             return  ResponseEntity.status(404).build();

        }
    }
    @DeleteMapping ("/{studentId}")
    public ResponseEntity<Void> deleteStudent(@PathVariable int studentId){
        try{
            studentServiceImplJpa.deleteStudent(studentId);
            return  ResponseEntity.status(200).build();
        }
        catch(Exception e){
             return  ResponseEntity.status(404).build();

        }

        
    }
    @GetMapping ("/fromArrayList")
    public ResponseEntity<List<Student>> getAllStudentFromArrayList(){

        try{
            studentServiceImplArraylist.getAllStudents();
            return  ResponseEntity.status(200).build();
        }
        catch(Exception e){
             return  ResponseEntity.status(404).build();

        }
    }
    @PostMapping ("/toArrayList")
    public ResponseEntity<Void> addStudentToArrayList(@RequestBody Student student){
         try{
            studentServiceImplArraylist.addStudent(student);
            return  ResponseEntity.status(200).build();
        }
        catch(Exception e){
             return  ResponseEntity.status(404).build();

        }
       
    }

     @GetMapping ("/fromArrayList/sorted")
    public ResponseEntity<List<Student>> getAllStudentSortedByNameFromArrayList(){

         try{

            return  ResponseEntity.status(200).body( studentServiceImplArraylist.getAllStudentSortedByName());
        }
        catch(Exception e){
             return  ResponseEntity.status(404).build();

        }
    }

}