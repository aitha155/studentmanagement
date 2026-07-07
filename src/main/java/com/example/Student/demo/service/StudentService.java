package com.example.Student.demo.service;


import com.example.Student.demo.model.Student;
import com.example.Student.demo.repository.StudentRepository;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Service

public class StudentService {
    @Autowired

    StudentRepository studentRepository;
    public String saveStudent(Student student) {
        System.out.println("Student id: " + student.getSid());
        System.out.println("Student age: " + student.getAge());
        System.out.println("Student name: " + student.getName());
        studentRepository.save(student);
        return "Student data saved successfully";

    }


     public List<Student> findAllStudents() {
        return studentRepository.findAll();
    }
    public Student findStudentById(@PathVariable int id) {
        return studentRepository.findById(id).get();
    }
    public String updateStudentById(@RequestBody Student student) {
        Student stu = studentRepository.findById(student.getSid()).get();
        System.out.println("Student id: " + stu.getSid());

        stu.setAge(student.getAge());
        stu.setName(student.getName());
        studentRepository.save(stu);
        return "Student data updated successfully";

    }
    public String deleteStudentById(@RequestBody Student student) {
        Student stu = studentRepository.findById(student.getSid()).get();
        System.out.println("Student id: " + stu.getSid());
        studentRepository.delete(stu);
        return "Student data deleted successfully";
    }

}
