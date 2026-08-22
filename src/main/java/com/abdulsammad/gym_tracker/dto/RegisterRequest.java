package com.abdulsammad.gym_tracker.dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class RegisterRequest {
	
	@NotBlank
	private String name;
	@Email
	@NotBlank
	private String email;
	@NotBlank
	@Size(min = 8 , max =16)
	private String password;
	
	@NotNull
	@Min(1)
	@Max(110)
	private Integer age;
	
	@NotNull
	@DecimalMin("50.0")
	@DecimalMax("300.0")
	private Double height;
	
	@NotNull
	@DecimalMin("10.0")
	@DecimalMax("200.0")
	private Double weight;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public Integer getAge() {
		return age;
	}

	public void setAge(Integer age) {
		this.age = age;
	}

	public Double getHeight() {
		return height;
	}

	public void setHeight(Double height) {
		this.height = height;
	}

	public Double getWeight() {
		return weight;
	}

	public void setWeight(Double weight) {
		this.weight = weight;
	}

}
