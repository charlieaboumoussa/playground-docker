package com.example.dockerspringdb.controller;

import com.example.dockerspringdb.model.Student;
import com.example.dockerspringdb.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class StudentController {

    @Autowired
    StudentService studentService;

    @RequestMapping("/students")
    public List<Student> getStudents(){
        return studentService.getStudents();
    }

    @RequestMapping("/add-student")
    public Student addStudent(){
        Student student = new Student();
        student.setName("test");
        student.setAge(26);
        return studentService.addStudent(student);
    }

}
