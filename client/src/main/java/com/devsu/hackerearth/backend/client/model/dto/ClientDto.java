package com.devsu.hackerearth.backend.client.model.dto;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClientDto {

	private Long id;

	@NotBlank(message = "Dni is required")
	@Size(min = 1, max = 100, message = "Dni must be between 1 and 20 characters")
	private String dni;

	@NotBlank(message = "Name is required")
	@Size(min = 2, max = 100, message = "Name must be between 2 and 100 characters")
	private String name;

	@NotBlank(message = "Password is required")
	@Size(min = 1, max = 100, message = "Password must be between 1 and 100 characters")
	private String password;

	@NotBlank(message = "Gender is required")
	private String gender;

	@NotNull(message = "Age is required")
	private int age;

	@NotBlank(message = "Address is required")
	private String address;

	@NotBlank(message = "Phone is required")
	private String phone;

	@NotNull(message = "Active status is required")
	private Boolean isActive;
}
