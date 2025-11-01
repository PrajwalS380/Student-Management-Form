package com.example.demo.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.example.demo.model.Student;
import com.example.demo.repository.StudentRepository;

@Component
public class StudentDao {
	
	@Autowired
	StudentRepository studentRepository;
	
	public String insertStudent(Student student) {
		studentRepository.save(student);
		return "Data Saved";
	}
	
	public List<Student> fetchAllStudent() {
		List<Student> list = studentRepository.findAll();
		return list;
	}

	public Optional<Student> fetchStudent(long l) {
		Optional<Student> os = studentRepository.findById((int)l);
		return os;
	}


}
