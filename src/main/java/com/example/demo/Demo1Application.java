package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.example.demo.model.Department;
import com.example.demo.repository.IDepartment;

@SpringBootApplication
public class Demo1Application implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(Demo1Application.class, args);
	}

	@Autowired
	private IDepartment departmentService;
	
	@Override
	public void run(String... args) throws Exception {
		// departmentService.save(new Department("Computer Science"));
		// departmentService.save(new Department("Mechanical Engineering"));	
		// departmentService.save(new Department("Electrical Engineering"));
		// departmentService.save(new Department("Civil Engineering"));
		// departmentService.save(new Department("Chemical Engineering"));
		
		
	}

}
