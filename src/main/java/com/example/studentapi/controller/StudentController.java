package com.example.studentapi.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.studentapi.model.Student;

import com.example.studentapi.service.StudentService;
import org.springframework.web.bind.annotation.GetMapping;



@RestController
@RequestMapping("/students")
public class StudentController {
    private final StudentService studentService;

    public StudentController(StudentService studentService){
        this.studentService = studentService;
    }

  
    @GetMapping("/all")
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }

    @PostMapping("/add")
    public String addStudent(@RequestBody Student student){
        studentService.addStudent(student);
        return "Student added!";
    }

    @GetMapping("/{name}")
    public Student getStudent(@PathVariable String name){
        return studentService.getStudent(name);
    }

    @PutMapping("/update/{name}")
    public String updateStudent(@PathVariable String name, @RequestBody Student updatedStudent){
        boolean updated = studentService.updateStudent(name, updatedStudent);
        return updated ? "student updated" : "student not found!";
    }

    @DeleteMapping("/delete/{name}")
    public String deleteStudent(@PathVariable String name){
        boolean deleted = studentService.deleteStudent(name);
        return deleted ? "student deleted" : "student not found";
    }
}
