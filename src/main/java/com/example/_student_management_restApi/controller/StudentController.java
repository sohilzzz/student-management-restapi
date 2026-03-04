package com.example._student_management_restApi.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example._student_management_restApi.dto.StudentRequestDTO;
import com.example._student_management_restApi.dto.StudentResponseDTO;
import com.example._student_management_restApi.model.Student;
import com.example._student_management_restApi.service.StudentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/students")
public class StudentController {
	
	private final StudentService service;
	
	public StudentController(StudentService service) {
		this.service=service;
	}
	
	//Post-Add Students
	@PostMapping
	public  ResponseEntity<String> addStudent(@Valid @RequestBody StudentRequestDTO student) {
		service.addStudent(student);
		return new ResponseEntity<>("Student Added Successfully.",HttpStatus.CREATED);
	}
	
	@PostMapping("/bulk")
	public ResponseEntity<String> addStudents( @RequestBody List<@Valid StudentRequestDTO> dtos) {
		
		service.addStudents(dtos);
		return new ResponseEntity<>("Students Added Successfully.",HttpStatus.CREATED);
	}
	
	
	//Get- getByID(int id)
	@GetMapping("/{id}")
	public ResponseEntity<StudentResponseDTO> getStudentByid(@PathVariable int id) {
		return new ResponseEntity<>(service.getById(id),HttpStatus.OK);
	}
	
	//Get-Get All Students
	@GetMapping
	public ResponseEntity<List<StudentResponseDTO>> getAllStudents(){
		return new ResponseEntity<>(service.getAllStudents(),HttpStatus.OK);
	}
	
	//Delete
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteById(@PathVariable int id) {
		service.deleteById(id);
		return  ResponseEntity.ok("Student Deleted Successfully..."); 
	}
	
	//Update
	
	@PutMapping("/{id}")
	public ResponseEntity<String> updatedStudent(@PathVariable int id, @Valid @RequestBody StudentRequestDTO student) {
		 service.updateStudent(id, student);
		 return new ResponseEntity<>("Student Updated",HttpStatus.OK);
	}
	
	
	
}





