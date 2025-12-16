package com.sachin.student_management.controller;

import com.sachin.student_management.exceptions.StudentNotFoundExceptions;
import com.sachin.student_management.model.Student;
import com.sachin.student_management.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/students")
public class StudentController {
    //project maintained by Sachin kumar dev
    @Autowired
    StudentService studentService;

    @GetMapping("/welcome")
    public String getWel(){
        return "Welcome Students";
    }

    //to take inputs in ? int float double etc
    @GetMapping
    public ResponseEntity getStudentById(@RequestParam("id")int id){
        try {
            return new ResponseEntity(studentService.getStudentById(id),HttpStatus.OK);
        }
        catch (StudentNotFoundExceptions e){
            return new ResponseEntity(e.getMessage(),HttpStatus.NOT_FOUND);
        }

    }

    //read or get the student by pathVariable
    @GetMapping("/id/{id}")
    public ResponseEntity<?> getStudentByPathVar(@PathVariable("id") int id){
        try{
            Student response= studentService.getStudentByPathVar(id);
            return new ResponseEntity<>(response,HttpStatus.OK);
        }
        catch (StudentNotFoundExceptions e){
            return new ResponseEntity<>(e.getMessage(),HttpStatus.BAD_REQUEST);
        }

    }

    //to create the input
    @PostMapping
    public ResponseEntity<String> addStudent(@RequestBody Student student){
        try {

            String response= studentService.addStudent(student);
            return new ResponseEntity<>(response, HttpStatus.CREATED);
        }
        catch (StudentNotFoundExceptions e){
            return new ResponseEntity<>(e.getMessage(),HttpStatus.BAD_REQUEST);
        }
    }

    //Update the age using input PathVariable
    @PutMapping("/id/{id}/age/{age}")
    public String updateAgeByPathVar(@PathVariable("id")int id,
                                     @PathVariable("age") int age){
        return studentService.updateAgeByPathVar(id,age);
    }

    // Update Age using input RequestParam
    @PutMapping
    public String updateAgeByRequestParam(@RequestParam("id") int id,
                                          @RequestParam("age") int age){
        return studentService.updateAgeByRequestParam(id,age);
    }

    //Get the list of all Student
    @GetMapping("/all")
    public List<Student> getAllStudents(){
        return studentService.getAllStudents();
    }

    //Delete a Student
    @DeleteMapping
    public String deleteStudent(@RequestParam("id") int id){
        return studentService.deleteStudent(id);
    }

}
