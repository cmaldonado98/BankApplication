package com.devsu.hackerearth.backend.account.model.dto;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class BankStatementDto {
    
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "UTC")
	private Date date;
	
	private String client;
	private String accountNumber;
	private String accountType;
	private Double initialAmount;
    private Boolean isActive;
	private String transactionType;
	private Double amount;
	private Double balance;
}
