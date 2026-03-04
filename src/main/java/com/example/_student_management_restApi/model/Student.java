package com.example._student_management_restApi.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name="students")
public class Student {
	
	
	@Id
	private int id;
	
	
	@NotBlank(message = "name cannot be empty")
	@Size(min=3,message="name must be atleast 3 characters")
	private String name;
	
	@NotBlank(message = "Course cannot be empty")
	private String course;
	
	public Student() {
		
	}
	
	public Student(int id , String name, String course) {
		this.id=id;
		this.name=name;
		this.course=course;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getCourse() {
		return course;
	}

	public void setCourse(String course) {
		this.course = course;
	}
	
	
}
