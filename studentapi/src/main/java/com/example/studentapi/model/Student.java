package com.example.studentapi.model;


public class Student {
    private String name;
    private int age;
    private char grade;
    private String email;

    public Student(){}

    public Student(String name, int age, char grade, String email){
        this.name = name;
        this.age = age;
        this.grade = grade;
        this.email = email;
    }

    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name = name;
    }

    public int getAge(){
        return age;
    }

    public void setAge(int age){
        this.age = age;
    }

    public String getGrade(){
        return grade;
    }

    public void setGrade(char grade){
        this.grade = grade;
    }

    public String getEmail(){
        return email;
    }

    public void setEmail(String email){
        this.email = email;
    }
}
