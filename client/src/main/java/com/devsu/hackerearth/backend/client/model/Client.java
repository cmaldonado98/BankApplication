package com.devsu.hackerearth.backend.client.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "clients")
public class Client extends Person {

	@NotBlank(message = "Password is required")
	@Size(min = 1, max = 100, message = "Password must be between 1 and 100 characters")
	@Column(name = "password", nullable = false)
	private String password;

	@NotNull(message = "Active status is required")
	@Column(name = "is_active", nullable = false)
	private Boolean isActive;
}
