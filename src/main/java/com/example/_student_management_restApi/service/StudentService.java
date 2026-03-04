package com.example._student_management_restApi.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example._student_management_restApi.dto.StudentRequestDTO;
import com.example._student_management_restApi.dto.StudentResponseDTO;
import com.example._student_management_restApi.exception.EmployeeNotFoundException;
import com.example._student_management_restApi.model.Student;
import com.example._student_management_restApi.repository.StudentRepository;

@Service
public class StudentService {
	
	private final StudentRepository repository;
	
	public StudentService(StudentRepository repository) {
		this.repository=repository;
	}
	
	public StudentResponseDTO addStudent(StudentRequestDTO dto) {
		
		Student student = new Student();
		student.setId(dto.getId());
		student.setName(dto.getName());
		student.setCourse(dto.getCourse());
		Student saved =repository.save(student);
		return new StudentResponseDTO(saved.getId(),saved.getName(),saved.getCourse());
	}
	
	public void addStudents(List<StudentRequestDTO> dtos) {
		
		List<Student> students = dtos.stream()
	            .map(dto -> {
	                if (repository.existsById(dto.getId())) {
	                    throw new RuntimeException("Duplicate ID: " + dto.getId());
	                }

	                Student student = new Student();
	                student.setId(dto.getId());
	                student.setName(dto.getName());
	                student.setCourse(dto.getCourse());
	                return student;
	            })
	            .toList();

	    repository.saveAll(students);
		
	}
	
	public StudentResponseDTO getById(int id) {
		
		Student student= repository.findById(id).orElseThrow(() -> new EmployeeNotFoundException("Student Not Found...."));
		
		return new StudentResponseDTO(student.getId(),student.getName(),student.getCourse());
	}
	
	public List<StudentResponseDTO> getAllStudents(){
		return repository.findAll().stream().map(student -> new StudentResponseDTO(student.getId(),student.getName(),student.getCourse())).toList();
	}
	
	//Delete
	public void deleteById(int id) {
		
		if(repository.findById(id).isEmpty()) {
			throw new EmployeeNotFoundException("Student with this is not Available ");
		}
		repository.deleteById(id);
	}
	
	
	
	//Update
	public StudentResponseDTO updateStudent(int id , StudentRequestDTO dto) {
		Student existing = repository.findById(id).orElseThrow(() -> new EmployeeNotFoundException("Student Not Found with ID...."));
		existing.setName(dto.getName());
		existing.setCourse(dto.getCourse());
		Student updated=repository.save(existing);
		return new StudentResponseDTO(updated.getId(),updated.getName(),updated.getCourse());
	}
	
	
	
	
}



