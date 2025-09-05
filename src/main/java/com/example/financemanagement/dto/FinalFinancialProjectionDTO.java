package com.example.financemanagement.dto;

import com.example.financemanagement.entity.User;
import jakarta.persistence.Column;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class FinalFinancialProjectionDTO {
    private Long idProjection;


    private Long userId;


    private BigDecimal projectedAmount;


    private LocalDate targetDate;


    private String status;
}
