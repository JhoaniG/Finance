package com.example.financemanagement.controller;

import com.example.financemanagement.dto.CapitalizationSettingsDTO;
import com.example.financemanagement.dto.FinalFinancialProjectionDTO;
import com.example.financemanagement.service.FinalFinancialProjectionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping ("/api/final-financial-projections")
public class FinalFinacialProjectionController {
    private  final FinalFinancialProjectionService finalFinancialProjectionService;
    public FinalFinacialProjectionController(FinalFinancialProjectionService finalFinancialProjectionService) {
        this.finalFinancialProjectionService = finalFinancialProjectionService;
    }
    @GetMapping ("/all")
    public ResponseEntity<List<FinalFinancialProjectionDTO>>getall(){
        List<FinalFinancialProjectionDTO> finalFinancialProjectionDTOS =finalFinancialProjectionService.getAllFinalFinancialProjections();
        return ResponseEntity.ok(finalFinancialProjectionDTOS);
    }

    @PostMapping("/create")
    public ResponseEntity<FinalFinancialProjectionDTO> createFinalFinancialProjection(@RequestBody FinalFinancialProjectionDTO finalFinancialProjectionDTO){
        finalFinancialProjectionService.createFinalFinancialProjection(finalFinancialProjectionDTO);
        return ResponseEntity.ok(finalFinancialProjectionDTO);

    }

    @PutMapping("/update/{id}")
    public ResponseEntity<FinalFinancialProjectionDTO> updateTransaction(
            @PathVariable Long id,
            @RequestBody FinalFinancialProjectionDTO finalFinancialProjectionDTO) {

        FinalFinancialProjectionDTO updatedfinal = finalFinancialProjectionService.updateFinalFinancialProjection(id, finalFinancialProjectionDTO);
        return ResponseEntity.ok(updatedfinal);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteTransaction(@PathVariable Long id) {
        finalFinancialProjectionService.deleteFinalFinancialProjection(id);
        return ResponseEntity.noContent().build(); // HTTP 204 No Content
    }


}
