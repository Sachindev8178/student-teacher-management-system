package com.sachin.student_management.repository;

import com.sachin.student_management.exceptions.StudentNotFoundExceptions;
import com.sachin.student_management.model.Student;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@Repository
public class StudentRepo {
    HashMap<Integer, Student> studentDb=new HashMap<>();

    public Student getStudentById(int id){
        if(!studentDb.containsKey(id)){
            throw new StudentNotFoundExceptions("Student with id: "+id+ " Not found");
        }
        return studentDb.get(id);
    }

    public String addStudent(Student student) {
        if(studentDb.containsKey(student.getId())){
            throw new StudentNotFoundExceptions("Id = "+student.getId()+" Already Exists");
        }
        studentDb.put(student.getId(),student);
        return "new Student Added";
    }

    public Student getStudentByPathVar(int id) {
        if(!studentDb.containsKey(id)){
            throw new StudentNotFoundExceptions("Id:= "+id+" is not Found So try another Id");
        }
        return studentDb.get(id);
    }

    public String updateAgeByPathVar(int id, int age) {
        if(!studentDb.containsKey(id)){
            throw new StudentNotFoundExceptions("This id is Incorrect and Not Found DataBase");
        }

        Student existingStudent=studentDb.get(id);
        existingStudent.setAge(age);
        studentDb.put(id,existingStudent);
        return "Age Added Successfully";
    }

    public String updateAgeByRequestParam(int id, int age) {
        if(!studentDb.containsKey(id)){
            throw new StudentNotFoundExceptions("Invalid Id");
        }
        Student existingStudent=studentDb.get(id);
        existingStudent.setAge(age);
        studentDb.put(id,existingStudent);
        return "Age Updated Successfully";
    }

    public List<Student> getAllStudents() {
        return new ArrayList<>(studentDb.values());
    }

    public String deleteStudent(int id) {
        if(!studentDb.containsKey(id)){
            throw new StudentNotFoundExceptions("Invalid Id");
        }
        else{
            studentDb.remove(id);
            return "Delete Student Successfully";
        }
    }

}
