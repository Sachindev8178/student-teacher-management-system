package com.sachin.student_management.service;

import com.sachin.student_management.model.Teacher;
import com.sachin.student_management.repository.TeacherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TeacherService {
    @Autowired
    TeacherRepository teacherRepository;
    public String addTeacher(Teacher teacher) {
        return teacherRepository.addTeacher(teacher);
    }

    public Teacher getTeacherByPath(int id) {
        return teacherRepository.getTeacherByPath(id);
    }

    public String updateCourseName(String course, int id) {
        return teacherRepository.updateCourseName(course,id);
    }

    public List<Teacher> getAllTeacher() {
        return teacherRepository.getAllTeacher();
    }

    public String DeleteTeacher(int id) {
        return teacherRepository.DeleteTeacher(id);
    }
}
