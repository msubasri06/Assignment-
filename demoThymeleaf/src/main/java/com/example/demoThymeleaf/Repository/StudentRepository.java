package com.example.demoThymeleaf.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demoThymeleaf.Model.StudentEntity;

@Repository
public interface StudentRepository extends JpaRepository<StudentEntity,Long>{

	
}
