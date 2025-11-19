package main.java.com.example.controller;

import com.example.studentapi.model.Student;

import main.java.com.example.studentapi.service.StudentService;

@RestController
@RequestMapping("/students")
public class StudentController {
    private final StudentService studentService;

    public StudentController(StudentService studentService){
        this.studentService = StudentService;
    }

    public List<Student> getAllStudents(){
        return studentService.getAllStudents();
    }

    @PostMapping("/add")
    public String addStudent(Student student){
        studentService.addStudent(student);
        return "Student added!";
    }

    @PutMapping("/update/{name}")
    public String updateStudent(@PathVariable String name, Student updatedStudent){
        boolean updated = studentService.updateStudent(name, updatedStudent);
        return updated? "student updated" : "student not found!";
    }

    @DeleteMapping("/delete/{name}")
    public String deleteStudent(@PathVariable String name){
        boolean deleted = studentService.deleteStudent(name);
        return deleted? "student deleted" : "student not found";
    }

}
