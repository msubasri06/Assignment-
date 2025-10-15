package com.example.demoThymeleaf.Service;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demoThymeleaf.Model.StudentEntity;
import com.example.demoThymeleaf.Repository.StudentRepository;

@Service
public class StudentService {
	@Autowired
	private StudentRepository repo;
	
	public List<StudentEntity>getAllStudents(){
		return repo.findAll();
		
	}
	
	public void saveStudent(StudentEntity s) {
		repo.save(s);
		
		
	}
	
	public StudentEntity getStudentById(Long id) {
		return repo.findById(id).orElse(null);
		
	}
	

	public void deleteStudent(Long id) {
			 repo.deleteById(id);
			 
			    }
	}