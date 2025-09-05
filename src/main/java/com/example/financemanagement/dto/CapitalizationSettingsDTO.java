package com.example.financemanagement.dto;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class CapitalizationSettingsDTO {
    private Long id;
    private Long userId;
    private String frequency; // e.g., "monthly", "quarterly", "annually"
    private BigDecimal interestRate;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;// e.g., 5.0 for 5%

}
