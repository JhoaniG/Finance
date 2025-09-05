package com.example.financemanagement.impl;

import com.example.financemanagement.dto.SavingMovementDTO;
import com.example.financemanagement.entity.SavingMovement;
import com.example.financemanagement.entity.SavingPlan;
import com.example.financemanagement.entity.User;
import com.example.financemanagement.repository.SavingMovementRepository;
import com.example.financemanagement.repository.SavingPlanRepository;
import com.example.financemanagement.repository.UserRepository;
import com.example.financemanagement.service.SavingMovementService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SavingPlanMovementServiceImpl implements SavingMovementService {
    private final SavingMovementRepository savingMovementRepository;
    private final ModelMapper modelMapper;
    private final SavingPlanRepository savingPlanRepository;


    public SavingPlanMovementServiceImpl(SavingMovementRepository savingMovementRepository, ModelMapper modelMapper, UserRepository userRepository, SavingPlanRepository savingPlanRepository) {
        this.savingMovementRepository = savingMovementRepository;
        this.modelMapper = modelMapper;
        this.savingPlanRepository = savingPlanRepository;

    }

    @Override
    public SavingMovementDTO createSavingMovement(SavingMovementDTO savingMovementDTO) {
        SavingMovement savingMovement=modelMapper.map(savingMovementDTO, SavingMovement.class);
        if (savingMovementDTO.getSavingId() != null) {
            SavingPlan savingPlan = savingPlanRepository.findById(savingMovementDTO.getSavingId())
                    .orElseThrow(() -> new RuntimeException("User not found with id: " + savingMovementDTO.getSavingId()));
            savingMovement.setSavingPlan(savingPlan);
        }

        savingMovement=savingMovementRepository.save(savingMovement);
        return modelMapper.map(savingMovement, SavingMovementDTO.class);
    }

    @Override
    public SavingMovementDTO getSavingMovementById(Long id) {
        return savingMovementRepository.findById(id).stream().map(savingMovement -> modelMapper.map(savingMovement, SavingMovementDTO.class))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Saving movement not found with id: " + id));
    }

    @Override
    public SavingMovementDTO updateSavingMovement(Long id, SavingMovementDTO savingMovementDTO) {
        if (savingMovementRepository.existsById(id)){
            SavingMovement savingMovement =modelMapper.map(savingMovementDTO, SavingMovement.class);
            savingMovement.setIdSavingMovement(id);
            savingMovement=savingMovementRepository.save(savingMovement);


            return modelMapper.map(savingMovement, SavingMovementDTO.class);
        }else {
            throw new RuntimeException("Saving movement not found with id: " + id);
        }

    }

    @Override
    public void deleteSavingMovement(Long id) {
        if (savingMovementRepository.existsById(id)){
            savingMovementRepository.deleteById(id);

        }else {
            throw new RuntimeException("Saving movement not found with id: " + id);
        }

    }

    @Override
    public SavingMovementDTO findSavingMovementByDescription(String description) {
        return null;
    }

    @Override
    public List<SavingMovementDTO> getAllSavingMovements() {
        List<SavingMovement> savingMovements=savingMovementRepository.findAll();
        return savingMovements.stream()
                .map(savingMovement -> modelMapper.map(savingMovement, SavingMovementDTO.class))
                .toList();
    }
}
