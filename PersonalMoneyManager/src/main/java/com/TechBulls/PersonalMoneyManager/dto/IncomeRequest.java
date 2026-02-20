package com.TechBulls.PersonalMoneyManager.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.tool.schema.extract.spi.ExtractionContext;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class IncomeRequest {

    @NotNull(message = "Amount is required")
    @Positive(message = "Income amount must be greater than zero")
    private BigDecimal amount;

    @NotBlank(message = "Income source is required")
    @Size(max = 50, message = "Income source must not exceed 50 characters")
    private String source;

    @NotNull(message = "Income date is required")
    @PastOrPresent(message = "Income date cannot be in the future")
    private LocalDate incomeDate;
}
