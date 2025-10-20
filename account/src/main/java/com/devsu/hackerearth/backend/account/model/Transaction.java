package com.devsu.hackerearth.backend.account.model;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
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
@Table(name = "transactions")
public class Transaction extends Base {

	@NotNull(message = "Date is required")
	@Column(name = "date", nullable = false)
	@Temporal(TemporalType.TIMESTAMP)
	private Date date;

	@NotBlank(message = "Type is required")
    @Column(name = "type", nullable = false, length = 50)
    @Size(max = 50, message = "Acount type must not exceed 50 characters")
	private String type;

	@NotNull(message = "Amount is required")
    @Column(name = "amount", nullable = false)
	private Double amount;

	@NotNull(message = "Balance is required")
    @Column(name = "balance", nullable = false)
	private Double balance;

	@NotNull(message = "Account ID is required")
	@Column(name = "account_id", nullable = false)
	private Long accountId;
}
