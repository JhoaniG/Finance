package com.example.financemanagement.impl;

import com.example.financemanagement.dto.FinalFinancialProjectionDTO;
import com.example.financemanagement.entity.FinalFinancialProjection;
import com.example.financemanagement.entity.User;
import com.example.financemanagement.repository.FinalFinacialProjectionRepository;
import com.example.financemanagement.repository.UserRepository;
import com.example.financemanagement.service.FinalFinancialProjectionService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FinanFinancialProjectionServiceImpl implements FinalFinancialProjectionService {
    private final FinalFinacialProjectionRepository finalFinacialProjectionRepository;
    private final ModelMapper modelMapper;
    private  final UserRepository userRepository;

    public FinanFinancialProjectionServiceImpl(FinalFinacialProjectionRepository finalFinacialProjectionRepository, ModelMapper modelMapper, UserRepository userRepository) {
        this.finalFinacialProjectionRepository = finalFinacialProjectionRepository;
        this.modelMapper = modelMapper;
        this.userRepository = userRepository;
    }

    @Override
    public FinalFinancialProjectionDTO createFinalFinancialProjection(FinalFinancialProjectionDTO finalFinancialProjectionDTO) {
        FinalFinancialProjection finalFinancialProjection =modelMapper.map(finalFinancialProjectionDTO, FinalFinancialProjection.class);
        if (finalFinancialProjectionDTO.getUserId() != null) {
            User user = userRepository.findById(finalFinancialProjectionDTO.getUserId())
                    .orElseThrow(() -> new RuntimeException("User not found with id: " + finalFinancialProjectionDTO.getUserId()));
            finalFinancialProjection.setUser(user);
        }
        finalFinancialProjection= finalFinacialProjectionRepository.save(finalFinancialProjection);
        return  modelMapper.map(finalFinancialProjection, FinalFinancialProjectionDTO.class);


    }

    @Override
    public FinalFinancialProjectionDTO getFinalFinancialProjectionById(Long id) {
        return finalFinacialProjectionRepository.findById(id)
                .map(finalFinancialProjection -> modelMapper.map(finalFinancialProjection, FinalFinancialProjectionDTO.class)).orElseThrow(()-> new RuntimeException("Final financial projection not found with id: " + id));
    }

    @Override
    public FinalFinancialProjectionDTO updateFinalFinancialProjection(Long id, FinalFinancialProjectionDTO finalFinancialProjectionDTO) {
        if (finalFinacialProjectionRepository.existsById(id)){
            FinalFinancialProjection finalFinancialProjection = modelMapper.map(finalFinancialProjectionDTO, FinalFinancialProjection.class);
            finalFinancialProjection.setIdProjection(id);
            finalFinancialProjection=finalFinacialProjectionRepository.save(finalFinancialProjection);
            return modelMapper.map(finalFinancialProjection, FinalFinancialProjectionDTO.class);
        }else {
            throw new RuntimeException("Final financial projection not found with id: " + id);
        }
    }

    @Override
    public void deleteFinalFinancialProjection(Long id) {
        if (finalFinacialProjectionRepository.existsById(id)){
            finalFinacialProjectionRepository.deleteById(id);


        }else{
            throw new RuntimeException("Final financial projection not found with id: " + id);
        }

    }

    @Override
    public FinalFinancialProjectionDTO findFinalFinancialProjectionByName(String name) {
        return null;
    }

    @Override
    public List<FinalFinancialProjectionDTO> getAllFinalFinancialProjections() {
        List<FinalFinancialProjection> finalFinancialProjections=finalFinacialProjectionRepository.findAll();
        return finalFinancialProjections.stream()
                .map(finalFinancialProjection -> modelMapper.map(finalFinancialProjection, FinalFinancialProjectionDTO.class))
                .toList();
    }
}
