package com.example.financemanagement.impl;

import com.example.financemanagement.dto.CapitalizationSettingsDTO;
import com.example.financemanagement.entity.CapitalizationSettings;
import com.example.financemanagement.entity.User;
import com.example.financemanagement.repository.CapitalizationSettingsRepository;
import com.example.financemanagement.repository.UserRepository;
import com.example.financemanagement.service.CapitalizationSettingsService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CapitalizationsSettingsServiceImpl implements CapitalizationSettingsService {
    private final CapitalizationSettingsRepository capitalizationSettingsRepository;
    private final ModelMapper modelMapper;
    private  final UserRepository userRepository;

    public CapitalizationsSettingsServiceImpl(CapitalizationSettingsRepository capitalizationSettingsRepository, ModelMapper modelMapper, UserRepository userRepository) {
        this.capitalizationSettingsRepository = capitalizationSettingsRepository;
        this.modelMapper = modelMapper;
        this.userRepository = userRepository;
    }

    @Override
    public CapitalizationSettingsDTO createSettings(CapitalizationSettingsDTO settingsDTO) {
        CapitalizationSettings capitalizationSettings=modelMapper.map(settingsDTO, CapitalizationSettings.class);
        if (settingsDTO.getUserId() != null) {
            User user = userRepository.findById(settingsDTO.getUserId())
                    .orElseThrow(() -> new RuntimeException("User not found with id: " + settingsDTO.getUserId()));
            capitalizationSettings.setUser(user);
        }
        capitalizationSettings=capitalizationSettingsRepository.save(capitalizationSettings);

        return modelMapper.map(capitalizationSettings, CapitalizationSettingsDTO.class);
    }

    @Override
    public CapitalizationSettingsDTO getSettingsById(Long id) {

        return capitalizationSettingsRepository.findById(id)
                .map(settings -> modelMapper.map(settings, CapitalizationSettingsDTO.class))
                .orElseThrow(() -> new RuntimeException("Settings not found with id: " + id));
    }

    @Override
    public CapitalizationSettingsDTO updateSettings(Long id, CapitalizationSettingsDTO settingsDTO) {
        if (capitalizationSettingsRepository.existsById(id)){
            CapitalizationSettings capitalizationSettings=modelMapper.map(settingsDTO, CapitalizationSettings.class);
            capitalizationSettings.setIdCapitalization(id);
            capitalizationSettings=capitalizationSettingsRepository.save(capitalizationSettings);
            return modelMapper.map(capitalizationSettings, CapitalizationSettingsDTO.class);

        }
        else{
            throw new RuntimeException("Settings not found with id: " + id);
        }
    }

    @Override
    public void deleteSettings(Long id) {
        if (capitalizationSettingsRepository.existsById(id)){
            capitalizationSettingsRepository.deleteById(id);

        }else{

            throw new RuntimeException("Settings not found with id: " + id);
        }



    }

    @Override
    public CapitalizationSettingsDTO findSettingsByUserId(Long userId) {

        return null;
    }

    @Override
    public List<CapitalizationSettingsDTO> getAllSettings() {
        List <CapitalizationSettings> settingsList = capitalizationSettingsRepository.findAll();
        return settingsList.stream()
                .map(settings -> modelMapper.map(settings, CapitalizationSettingsDTO.class))
                .toList();
    }
}
