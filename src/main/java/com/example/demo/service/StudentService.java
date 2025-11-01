package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.dao.StudentDao;
import com.example.demo.exceptionhandling.IdCannotBeZeroException;
import com.example.demo.exceptionhandling.InvalidIdException;
import com.example.demo.exceptionhandling.StudentNotFoundException;
import com.example.demo.model.Student;
import com.example.demo.repository.StudentRepository;

@Service
public class StudentService {

	@Autowired
    StudentDao studentDao;
	
	@Autowired
	StudentRepository studentRepository;

	public String insertStudent(Student student) {
		return studentDao.insertStudent(student);
	}

	public List<Student> fetchAllStudent() throws StudentNotFoundException{
		List<Student> list = studentDao.fetchAllStudent();
		if (list.isEmpty()) {
			throw new StudentNotFoundException("Student Not Found");
		} else {
			return list;
		}
	}

	public Object fetchStudent(int id) {
		Optional<Student> optional = studentDao.fetchStudent(id);
		if(id<=0) {
			throw new IdCannotBeZeroException("ID Cannot be Zero");
		}
		else if (optional.isPresent()) {
			return optional.get();
		} else
			throw new InvalidIdException("Invalid ID");
	}

	public Student editStudent(int id,Student student) {
		Optional<Student> optional = studentDao.fetchStudent(id);
		if(id<=0) {
			throw new IdCannotBeZeroException("ID Cannot be Zero");
		}else if (optional.isPresent()) {
			student.setId(id);
			return studentRepository.save(student);
		}else {
			throw new StudentNotFoundException("Student Not Found");
		 }
	}

	public String removeStudent(int id) {
		Optional<Student> os = studentDao.fetchStudent(id);
		if(id<=0) {
			throw new IdCannotBeZeroException("ID Cannot be Zero");
		}
		else if (os.isPresent()) {
			studentRepository.deleteById(id);
			return "data deleted";
		} else
			throw new StudentNotFoundException("Student Not Found");
	}
}

