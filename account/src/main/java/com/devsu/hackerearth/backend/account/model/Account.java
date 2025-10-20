package com.devsu.hackerearth.backend.account.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;
import javax.validation.constraints.Min;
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
@Table(name = "accounts")
public class Account extends Base {

    @NotBlank(message = "Account number is required")
    @Column(name = "number", unique = true, nullable = false, length = 20)
    @Size(min = 2, max = 20, message = "Acount number must be between 5 and 20 characters")
    private String number;

    @NotBlank(message = "Account type is required")
    @Column(name = "type", nullable = false, length = 50)
    @Size(max = 50, message = "Acount type must not exceed 50 characters")
    private String type;

    @NotNull(message = "Initial amount is required")
    @Column(name = "initial_amount", nullable = false)
    @Min(value = 0, message = "Initial amount must be zero or positive")
    private Double initialAmount;

    @NotNull(message = "Active status is required")
    @Column(name = "is_active", nullable = false)
    private Boolean isActive;

    @NotNull(message = "Client ID is required")
    @Column(name = "client_id", nullable = false)
    private Long clientId;
}
