package com.example.financemanagement.controller;

import com.example.financemanagement.dto.CapitalizationSettingsDTO;
import com.example.financemanagement.dto.TransactionDTO;
import com.example.financemanagement.service.CapitalizationSettingsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping ("/api/capitalizations-settings")
public class CapitalizationsSettingsController {
    private  final CapitalizationSettingsService capitalizationSettingsService;
    public CapitalizationsSettingsController(CapitalizationSettingsService capitalizationSettingsService) {
        this.capitalizationSettingsService = capitalizationSettingsService;
    }
    @GetMapping("/all")
    public ResponseEntity<List<CapitalizationSettingsDTO>> getAllSettings() {
        List<CapitalizationSettingsDTO> settings = capitalizationSettingsService.getAllSettings();
        return ResponseEntity.ok(settings);
    }


    @PostMapping("/create")
    public ResponseEntity<CapitalizationSettingsDTO> createSettings(@RequestBody  CapitalizationSettingsDTO settingsDTO) {
        CapitalizationSettingsDTO createdSettings = capitalizationSettingsService.createSettings(settingsDTO);
        return ResponseEntity.ok(createdSettings);
    }
    @PutMapping("/update/{id}")
    public ResponseEntity<CapitalizationSettingsDTO> updateTransaction(
            @PathVariable Long id,
            @RequestBody CapitalizationSettingsDTO capitalizationSettingsDTO) {

        CapitalizationSettingsDTO updatedcapitaliza = capitalizationSettingsService.updateSettings(id, capitalizationSettingsDTO);
        return ResponseEntity.ok(updatedcapitaliza);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteTransaction(@PathVariable Long id) {
        capitalizationSettingsService.deleteSettings(id);
        return ResponseEntity.noContent().build(); // HTTP 204 No Content
    }

}
