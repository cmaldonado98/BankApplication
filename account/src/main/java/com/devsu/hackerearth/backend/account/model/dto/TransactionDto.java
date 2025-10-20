package com.devsu.hackerearth.backend.account.model.dto;

import java.util.Date;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class TransactionDto {

	private Long id;

	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "UTC")
	private Date date;

	@NotBlank(message = "Type is required")
	@Size(max = 50, message = "Acount type must not exceed 50 characters")
	private String type;

	@NotNull(message = "Amount is required")
	private Double amount;

	private Double balance;

	@NotNull(message = "Account ID is required")
	private Long accountId;
}
