package com.example._student_management_restApi.dto;

import jakarta.validation.constraints.NotBlank;

public class StudentRequestDTO {
	
	//@NotNull(message="id cannot be null")
	private Integer id;

	@NotBlank(message="name cannot be empty")
	private String name;
	
	@NotBlank(message = "course cannot be empty")
	private String course;
	
	
	

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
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
