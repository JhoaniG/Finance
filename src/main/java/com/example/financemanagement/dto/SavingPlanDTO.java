package com.example.financemanagement.dto;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class SavingPlanDTO {
    private Long idSavingPlan;
    private String goalName;
    private BigDecimal targetAmount;
    private LocalDate targetDate;
    private BigDecimal currentAmount;
    private Long userId;

}
