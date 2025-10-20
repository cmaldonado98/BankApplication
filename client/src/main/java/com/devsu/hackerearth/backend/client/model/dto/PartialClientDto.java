package com.devsu.hackerearth.backend.client.model.dto;

import javax.validation.constraints.NotNull;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Builder;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PartialClientDto {

    @NotNull(message = "Active status is required")
    private Boolean isActive;
}
