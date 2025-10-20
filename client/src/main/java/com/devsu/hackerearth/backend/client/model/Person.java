package com.devsu.hackerearth.backend.client.model;

import javax.persistence.Column;
import javax.persistence.MappedSuperclass;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import lombok.Getter;
import lombok.Setter;

@MappedSuperclass
@Getter
@Setter
public class Person extends Base {

	@NotBlank(message = "Name is required")
	@Size(min = 2, max = 100, message = "Name must be between 2 and 100 characters")
	@Column(name = "name", nullable = false, length = 100)
	private String name;

	@NotBlank(message = "Dni is required")
	@Size(min = 1, max = 100, message = "Dni must be between 1 and 20 characters")
	@Column(name = "dni", nullable = false, length = 100)
	private String dni;

	@NotBlank(message = "Gender is required")
	@Column(name = "gender", nullable = false, length = 10)
	private String gender;

	@NotNull(message = "Age is required")
	@Column(name = "age", nullable = false)
	private int age;

	@NotBlank(message = "Address is required")
	@Size(max = 255, message = "Address must not exceed 255 characters")
	@Column(name = "address", nullable = false)
	private String address;
	
	@NotBlank(message = "Phone is required")
	@Column(name = "phone", nullable = false)
	private String phone;
}
