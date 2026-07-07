package com.example.Student.demo.controller;

import com.example.Student.demo.model.Student;
import com.example.Student.demo.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


import java.security.Provider;
import java.util.List;

@RestController
@RequestMapping("/api/student")

public class StudentController {
    @Autowired
    StudentService studentService;

    @GetMapping()

    public String saveData(@RequestBody Student student) {
        return studentService.saveStudent(student);
    }

    @PostMapping

     public List<Student> findAll() {
        return studentService.findAllStudents();
    }
    @GetMapping("/id/{id}")
    public Student findById(@PathVariable int id) {
        return studentService.findStudentById(id);
    }
    @PutMapping("update/{id}")
    public String updateData(@RequestBody Student student) {
        return studentService.updateStudentById(student);
    }
    @DeleteMapping("delete/{id}")
    public String deleteData(@RequestBody Student student) {
        return studentService.deleteStudentById(student);
    }

}

