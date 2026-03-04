package com.example._student_management_restApi.repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example._student_management_restApi.model.Student;

/*
@Repository
public class StudentRepository {

	//private final Map<Integer,Student> database = new HashMap<>();
	 private final Map<Integer, Student> database = new HashMap<>();
	
	public void save(Student student) {
		database.put(student.getId(), student);
	}
	
	public void saveAll(List<Student> students) {
		for(Student s :students) {
			database.put(s.getId(), s);
		}
	}
	
	
	public Optional<Student> findById(int id){
		return Optional.ofNullable(database.get(id));
	}
	
	public List<Student> findAll(){ 
		return new ArrayList<>(database.values());  
	}
	
	//to Delete
	public void deleteById(int id) {
		database.remove(id);
	}
}
*/



public interface StudentRepository extends JpaRepository<Student,Integer> {
}

