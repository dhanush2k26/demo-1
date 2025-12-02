package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.Student;

public interface IStudent extends JpaRepository<Student, Long> { 

}
