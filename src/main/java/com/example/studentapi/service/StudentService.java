package com.example.studentapi.service;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.studentapi.model.Student;

@Service
public class StudentService {
    private List<Student> students = new ArrayList<>();

    public List<Student> getAllStudents(){
        return students;
    }

    public Student getStudent(String name){
        return students.stream().filter(student -> student.getName().equalsIgnoreCase(name)).findFirst().orElse(null);
    }

    public void addStudent(Student student){
        students.add(student);
    }

    public boolean updateStudent(String name, Student updatedStudent){
        for(int i=0;i<students.size();i++){
            if(students.get(i).getName().equalsIgnoreCase(name)){
                students.set(i, updatedStudent);
                return true;
            }
        }
        return false;
    }

    public boolean deleteStudent(String name){
        return students.removeIf(Student -> Student.getName().equalsIgnoreCase(name));
    }


}
