package com.devsu.hackerearth.backend.account.model.dto;

import javax.validation.constraints.NotNull;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PartialAccountDto {

	@NotNull(message = "Active status is required")
	private Boolean isActive;
}
