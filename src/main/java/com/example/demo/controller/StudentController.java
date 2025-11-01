package com.example.demo.controller;
import com.example.demo.service.StudentService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Student;

@RestController
@RequestMapping("/students")
public class StudentController {

	@Autowired
	StudentService studentService;

	@PostMapping("/add")
	public String insertStudent(@RequestBody Student student){
		return studentService.insertStudent(student);
	}
	
	@GetMapping("/getAll")
	public List<Student> fetchAllStudent() {
		return studentService.fetchAllStudent();
	}
	
	@GetMapping("getStudent/{id}")
	public Object fetchStudent(@PathVariable int id) {
		Object o = studentService.fetchStudent(id);
		return o;
	}
	
	@PutMapping("/modify/{id}")
	public Student editStudent(@PathVariable int id,@RequestBody Student student) {
		return studentService.editStudent(id,student);
	}
	
	@DeleteMapping("/remove/{id}")
	public String removeStudent(@PathVariable int id) {
		return studentService.removeStudent(id);
	}
}
