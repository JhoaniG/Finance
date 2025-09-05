package com.example.financemanagement.impl;

import com.example.financemanagement.dto.SavingPlanDTO;
import com.example.financemanagement.entity.SavingPlan;
import com.example.financemanagement.entity.User;
import com.example.financemanagement.repository.SavingPlanRepository;
import com.example.financemanagement.repository.UserRepository;
import com.example.financemanagement.service.SavingPlanService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SavingPlanServiceImpl implements SavingPlanService {
private final SavingPlanRepository savingPlanRepository;
private final ModelMapper modelMapper;
private  final UserRepository userRepository;

    public SavingPlanServiceImpl(SavingPlanRepository savingPlanRepository, ModelMapper modelMapper, UserRepository userRepository) {
        this.savingPlanRepository = savingPlanRepository;
        this.modelMapper = modelMapper;
        this.userRepository = userRepository;
    }

    @Override
    public SavingPlanDTO createSavingPlan(SavingPlanDTO savingPlanDTO) {
        SavingPlan savingPlan= modelMapper.map(savingPlanDTO, SavingPlan.class);
        if (savingPlanDTO.getUserId() != null) {
            User user = userRepository.findById(savingPlanDTO.getUserId())
                    .orElseThrow(() -> new RuntimeException("User not found with id: " + savingPlanDTO.getUserId()));
            savingPlan.setUser(user);
        }
        savingPlan=savingPlanRepository.save(savingPlan);

        return modelMapper.map(savingPlan, SavingPlanDTO.class);
    }

    @Override
    public SavingPlanDTO getSavingPlanById(Long id) {
        return savingPlanRepository.findById(id).stream().map(savingPlan -> modelMapper.map(savingPlan, SavingPlanDTO.class))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Saving Plan not found with id: " + id));
    }

    @Override
    public SavingPlanDTO updateSavingPlan(Long id, SavingPlanDTO savingPlanDTO) {
        if (savingPlanRepository.existsById(id)){
            SavingPlan savingPlan= modelMapper.map(savingPlanDTO, SavingPlan.class);
            savingPlan.setIdSavingPlan(id);
            savingPlan=savingPlanRepository.save(savingPlan);
            return modelMapper.map(savingPlan, SavingPlanDTO.class);
        }else {
            throw new RuntimeException("Saving Plan not found with id: " + id);
        }

    }

    @Override
    public void deleteSavingPlan(Long id) {
        if (savingPlanRepository.existsById(id)){
            savingPlanRepository.deleteById(id);
        }else{
            throw new RuntimeException("Saving Plan not found with id: " + id);
        }

    }

    @Override
    public SavingPlanDTO findSavingPlanByName(String name) {
        return null;
    }

    @Override
    public List<SavingPlanDTO> getAllSavingPlans() {
        List<SavingPlan> savingPlans=savingPlanRepository.findAll();
        return savingPlans.stream()
        .map(savingPlan -> modelMapper.map(savingPlan, SavingPlanDTO.class))
                .toList();
    }
}
