package com.TechBulls.PersonalMoneyManager.repository;

import com.TechBulls.PersonalMoneyManager.Entity.Income;
import com.TechBulls.PersonalMoneyManager.dto.IncomeResponse;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IncomeRepository extends JpaRepository<Income, Long> {
    Boolean existsByIdAndUser_Id(Long id, Long userId);
    Boolean existsByUser_Id(Long userId);

    List<Income> findAllByUser_Id(Long userId);

    List<Income> findTop5ByUser_IdOrderByCreatedAtDesc(Long userId);
}
