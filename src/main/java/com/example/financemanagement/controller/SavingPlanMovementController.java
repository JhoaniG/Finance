package com.example.financemanagement.controller;

import com.example.financemanagement.dto.SavingMovementDTO;
import com.example.financemanagement.dto.SavingPlanDTO;
import com.example.financemanagement.entity.SavingMovement;
import com.example.financemanagement.repository.SavingMovementRepository;
import com.example.financemanagement.service.SavingMovementService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping ("/api/saving-plan-movements")
public class SavingPlanMovementController {
    private  final SavingMovementService savingMovementService;

    public SavingPlanMovementController(SavingMovementRepository savingMovementRepository, SavingMovementService savingMovementService) {

        this.savingMovementService = savingMovementService;
    }
    @GetMapping ("/all")
    public ResponseEntity<List<SavingMovementDTO>>getall(){
        List<SavingMovementDTO> savingMovements = savingMovementService.getAllSavingMovements();
        return ResponseEntity.ok(savingMovements);


    }

    @PostMapping("/create")
    public ResponseEntity<SavingMovementDTO> createSavingMovement(@RequestBody  SavingMovementDTO savingMovementDTO) {
        SavingMovementDTO createdSavingMovement = savingMovementService.createSavingMovement(savingMovementDTO);
        return ResponseEntity.ok(createdSavingMovement);

    }
    @PutMapping("/update/{id}")
    public ResponseEntity<SavingMovementDTO> updateTransaction(
            @PathVariable Long id,
            @RequestBody SavingMovementDTO savingPlanDTO) {

        SavingMovementDTO updatedSavingPlanMovement = savingMovementService.updateSavingMovement(id, savingPlanDTO);
        return ResponseEntity.ok(updatedSavingPlanMovement);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteTransaction(@PathVariable Long id) {
        savingMovementService.deleteSavingMovement(id);
        return ResponseEntity.noContent().build(); // HTTP 204 No Content
    }



}
