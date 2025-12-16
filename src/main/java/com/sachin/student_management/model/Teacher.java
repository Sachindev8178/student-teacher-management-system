package com.sachin.student_management.model;

//import lombok.AllArgsConstructor;
//import lombok.Getter;
//import lombok.NoArgsConstructor;
//import lombok.Setter;
//
//@AllArgsConstructor
//@NoArgsConstructor
//@Setter
//@Getter

public class Teacher {
    private int id;
    private String name;
    private int salary;
    private String course;

    public Teacher(String course,int id,int salary,String name) {
        this.course = course;
        this.id=id;
        this.name=name;
        this.salary=salary;
    }

    public String getCourse() {
        return course;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getSalary() {
        return salary;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }
}
