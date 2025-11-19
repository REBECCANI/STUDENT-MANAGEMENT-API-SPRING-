package main.java.com.example.studentapi.service;
import java.util.List;

import com.example.studentapi.model.Student;

public class StudentService {
    private List<Student> students = new ArrayList<>();

    public List<Student> getAllStudents(){
        return students;
    }

    public addStudent(Student student){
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
        students.removeIf(Student -> Student.getName().equalsIgnoreCase(name));
    }


}
