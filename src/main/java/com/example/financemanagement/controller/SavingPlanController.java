package com.example.financemanagement.controller;

import com.example.financemanagement.dto.FinalFinancialProjectionDTO;
import com.example.financemanagement.dto.SavingPlanDTO;
import com.example.financemanagement.dto.TransactionDTO;
import com.example.financemanagement.entity.SavingPlan;
import com.example.financemanagement.service.SavingPlanService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping ("/api/saving-plans")
public class SavingPlanController {
    private  final SavingPlanService savingPlanService;

    public SavingPlanController(SavingPlanService savingPlanService) {
        this.savingPlanService = savingPlanService;
    }
@GetMapping("/all")
    public ResponseEntity<List<SavingPlanDTO>> getAllSavingPlans() {
    List<SavingPlanDTO> savingPlans = savingPlanService.getAllSavingPlans();
    return ResponseEntity.ok(savingPlans);
}

@PostMapping("/create")
    public ResponseEntity<SavingPlanDTO> createSavingPlan(@RequestBody  SavingPlanDTO savingPlanDTO) {
    SavingPlanDTO createdSavingPlan = savingPlanService.createSavingPlan(savingPlanDTO);
    return ResponseEntity.ok(createdSavingPlan);

}

    @PutMapping("/update/{id}")
    public ResponseEntity<SavingPlanDTO> updateTransaction(
            @PathVariable Long id,
            @RequestBody SavingPlanDTO savingPlanDTO) {

        SavingPlanDTO updatedSavingPlan = savingPlanService.updateSavingPlan(id, savingPlanDTO);
        return ResponseEntity.ok(updatedSavingPlan);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteTransaction(@PathVariable Long id) {
        savingPlanService.deleteSavingPlan(id);
        return ResponseEntity.noContent().build(); // HTTP 204 No Content
    }
}
