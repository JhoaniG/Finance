package com.example.financemanagement.repository;

import com.example.financemanagement.entity.CapitalizationSettings;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigDecimal;

public interface CapitalizationSettingsRepository extends JpaRepository<CapitalizationSettings, Long> {

}
