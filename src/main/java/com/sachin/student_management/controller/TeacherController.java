package com.sachin.student_management.controller;

import com.sachin.student_management.model.Teacher;
import com.sachin.student_management.service.TeacherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class TeacherController {

    @Autowired
    TeacherService teacherService;

    @PostMapping("/teachers")
    public String addTeacher(@RequestBody Teacher teacher){
        return teacherService.addTeacher(teacher);
    }

    @GetMapping("/teachers/id/{id}")
    public Teacher getTeacherByPath(@PathVariable int id){
        return teacherService.getTeacherByPath(id);
    }

    @PutMapping("/teachers/id/{id}/course/{course}")
    public String updateCourseName(@PathVariable String course,@PathVariable int id){
        return teacherService.updateCourseName(course,id);
    }
    @GetMapping("/teachers/all")
    public List<Teacher> getAllTeacher(){
        return teacherService.getAllTeacher();
    }

    @DeleteMapping("/teacher")
    public String DeleteTeacher(@RequestParam("id") int id){
        return teacherService.DeleteTeacher(id);
    }
}
