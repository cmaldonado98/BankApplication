package com.devsu.hackerearth.backend.account.model.dto;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class AccountDto {

	private Long id;

	@NotBlank(message = "Account number is required")
	@Size(min = 2, max = 20, message = "Acount number must be between 2 and 20 characters")
	private String number;

	@NotBlank(message = "Account type is required")
	@Size(max = 50, message = "Acount type must not exceed 50 characters")
	private String type;

	@NotNull(message = "Initial amount is required")
    @Min(value = 0, message = "Initial amount must be zero or positive")
	private Double initialAmount;

	@NotNull(message = "Active status is required")
	private Boolean isActive;

	@NotNull(message = "Client ID is required")
	private Long clientId;
}
