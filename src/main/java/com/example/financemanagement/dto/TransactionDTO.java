package com.example.financemanagement.dto;

import lombok.*;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class TransactionDTO {
    private Long id;
    private String type;
    private Long categoryId;
    private LocalDateTime date;
    private String description;
    private Long userId;
    private  String status;

}
