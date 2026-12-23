package com.edutech.progressive.controller;

import com.edutech.progressive.entity.Teacher;
import com.edutech.progressive.service.TeacherService;
import com.edutech.progressive.service.impl.TeacherServiceImplJpa;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@RestController 
@RequestMapping ("/teacher")
public class TeacherController {
    @Autowired 
    private TeacherService teacherService;


    public TeacherController(TeacherService teacherService) {
        this.teacherService = teacherService;
    }

    @GetMapping 
    public ResponseEntity<List<Teacher>> getAllTeachers() {
        try{
       return ResponseEntity.status(200).body(teacherService.getAllTeachers());
        }
        catch(Exception e){
             return ResponseEntity.status(404).build();
        }
    }

    @GetMapping ("/{teacherId}")
    public ResponseEntity<Teacher> getTeacherById(@PathVariable  int teacherId) {

        try{
       return ResponseEntity.status(200).body(teacherService.getTeacherById(teacherId));
        }
        catch(Exception e){
             return ResponseEntity.status(404).build();
        }
    }

    @PostMapping 

    public ResponseEntity<Integer> addTeacher(@RequestBody Teacher teacher) {
       try{
       return ResponseEntity.status(201).body(teacherService.addTeacher(teacher));
        }
        catch(Exception e){
             return ResponseEntity.status(404).build();
        }
    }

    @PutMapping ("/{teacherId}")

    public ResponseEntity<Void> updateTeacher(@PathVariable int teacherId,@RequestBody Teacher teacher) {

        try{
            teacher.setTeacherId(teacherId);
            teacherService.updateTeacher(teacher);
       return ResponseEntity.status(200).build();
        }
        catch(Exception e){
             return ResponseEntity.status(404).build();
        }
    }

    @DeleteMapping ("/{teacherId}")

    public ResponseEntity<Void> deleteTeacher(@PathVariable  int teacherId) {

        try{
            teacherService.deleteTeacher(teacherId);
       return ResponseEntity.status(204).build();
        }
        catch(Exception e){
             return ResponseEntity.status(204).build();
        }
    }

    @GetMapping ("/sorted")

    public ResponseEntity<List<Teacher>> getTeacherSortedByYearsOfExperience() {

        try{
       return ResponseEntity.status(200).body(teacherService.getTeacherSortedByExperience());
        }
        catch(Exception e){
             return ResponseEntity.status(404).build();
        }
        
    }
}
