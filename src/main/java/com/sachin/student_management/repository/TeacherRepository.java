package com.sachin.student_management.repository;

import com.sachin.student_management.model.Teacher;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@Repository
public class TeacherRepository {

    HashMap<Integer,Teacher> teacherDb=new HashMap<>();


    public String addTeacher(Teacher teacher) {
        if(teacherDb.containsKey(teacher.getId())){
            return "teacher Already added";
        }
        teacherDb.put(teacher.getId(),teacher);
        return "teacher added Successfully";
    }

    public Teacher getTeacherByPath(int id) {
        if(!teacherDb.containsKey(id)){
            return null;
        }
        return teacherDb.get(id);
    }

    public String updateCourseName(String course, int id) {
        if(!teacherDb.containsKey(id)){
            return "Invalid Id";
        }

        Teacher existingTeacher=teacherDb.get(id);
        existingTeacher.setCourse(course);
        teacherDb.put(id,existingTeacher);
        return "Course changed Successfully";
    }

    public List<Teacher> getAllTeacher() {
        return new ArrayList<>(teacherDb.values());
    }

    public String DeleteTeacher(int id) {
        if(!teacherDb.containsKey(id)){
            return "Invalid Id";
        }
        teacherDb.remove(id);

        return "Teacher Deleted Successfully";
    }
}
