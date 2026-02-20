package com.TechBulls.PersonalMoneyManager.repository;

import com.TechBulls.PersonalMoneyManager.Entity.SavingsGoals;
import com.TechBulls.PersonalMoneyManager.Entity.User;
import org.springframework.data.domain.Limit;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SavingsGoalsRepository extends JpaRepository<SavingsGoals,Long> {

    List<SavingsGoals> user(User user);

    Boolean existsByUser_Id(Long userId);

    List<SavingsGoals> findByUser_Id(Long userId);

    Boolean findByIdAndUser_Id(Long id, Long userId);

    Boolean existsByIdAndUser_Id(Long id, Long userId);

    List<SavingsGoals> findAllByUser_Id(Long userId);
}
