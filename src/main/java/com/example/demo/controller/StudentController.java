package com.example.demo.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Department;
import com.example.demo.model.Student;
import com.example.demo.repository.IDepartment;
import com.example.demo.repository.IStudent;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/api/")
public class StudentController {
    @Autowired
    private IDepartment iDepartment;

    @Autowired
    private IStudent iStudent;

    @GetMapping("/students")
    public List<Student> getAllEmployee() {
        List<Department> d = iDepartment.findAll();
        List<Student> s = iStudent.findAll();
        List<Student> students = new ArrayList<>();

        for (var std : s) {

            for (var dep : d) {

                if (std.getDescription_id() == dep.getId()) {
                    std.setName(std.getName());
                    std.setEmail(std.getEmail());
                    std.setAge(std.getAge());
                    std.setDescription_name(dep.getName());
                    students.add(std);
                }
            }
        }
        return students;
    }

    @PostMapping("/students")
    public Student createStudent(@RequestBody Student student) {
        return iStudent.save(student);
    }

    @GetMapping("/students/{id}")
    public Student getStudentById(@PathVariable Long id) {
        return iStudent.findById(id).orElseThrow();
    }

    @PutMapping("/students/{id}")
    public Student updateStudent(@PathVariable Long id, @RequestBody Student studentDetails) {
        Student student = iStudent.findById(id).orElseThrow();
        student.setName(studentDetails.getName());
        student.setEmail(studentDetails.getEmail());
        student.setAge(studentDetails.getAge());
        student.setDescription_id(studentDetails.getDescription_id());
        return iStudent.save(student);

    }

    @DeleteMapping("/students/{id}")
    public void deleteStudent(@PathVariable Long id) {
        iStudent.deleteById(id);
    }

    
}
