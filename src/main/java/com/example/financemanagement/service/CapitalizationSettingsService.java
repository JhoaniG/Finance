package com.example.financemanagement.service;

import com.example.financemanagement.dto.CapitalizationSettingsDTO;

import java.util.List;

public interface CapitalizationSettingsService {
    CapitalizationSettingsDTO createSettings(CapitalizationSettingsDTO settingsDTO);
    CapitalizationSettingsDTO getSettingsById(Long id);
    CapitalizationSettingsDTO updateSettings(Long id, CapitalizationSettingsDTO settingsDTO);
    void deleteSettings(Long id);
    CapitalizationSettingsDTO findSettingsByUserId(Long userId);
    List<CapitalizationSettingsDTO> getAllSettings();

}
