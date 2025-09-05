package com.example.financemanagement.dto;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class SavingMovementDTO {
    private Long idSavingMovement;
    private LocalDateTime movementDate;
    private BigDecimal amount;
    private String movementType;
    private Long savingId;
}
