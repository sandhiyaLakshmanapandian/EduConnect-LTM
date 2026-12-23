package com.edutech.progressive.service.impl;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.edutech.progressive.entity.Teacher;
import com.edutech.progressive.service.TeacherService;

public class TeacherServiceImplArraylist implements TeacherService {

    List<Teacher> teacherList = new ArrayList<>();

    @Override
    public List<Teacher> getAllTeachers() throws Exception{
       return teacherList;
    }

    @Override
    public Integer addTeacher(Teacher teacher) throws Exception {
        teacherList.add(teacher);
        return teacherList.size();
    }

    @Override
    public List<Teacher> getTeacherSortedByExperience() throws Exception{
        Collections.sort(teacherList);
        return teacherList;
    }
    

}