package com.sachin.student_management.model;

//import lombok.AllArgsConstructor;
//import lombok.Getter;
//import lombok.NoArgsConstructor;
//import lombok.Setter;
//
//@NoArgsConstructor
//@AllArgsConstructor
//@Setter
//@Getter

public class Student {

    private int id;

    private String name;

    private int marks;

    private int age;

    private int rollNo;

    public Student(int age,int marks,String name,int id,int rollNo) {
        this.age = age;
        this.id=id;
        this.name=name;
        this.marks=marks;
        this.rollNo=rollNo;
    }

    public int getAge() {
        return age;
    }

    public int getId() {
        return id;
    }

    public int getMarks() {
        return marks;
    }

    public String getName() {
        return name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setMarks(int marks) {
        this.marks = marks;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getRollNo() {
        return rollNo;
    }
    public void setRollNo(int rollNo){
        this.rollNo=rollNo;
    }
}
