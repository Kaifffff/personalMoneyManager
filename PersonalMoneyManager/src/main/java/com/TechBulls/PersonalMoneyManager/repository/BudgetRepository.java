package com.TechBulls.PersonalMoneyManager.repository;

import com.TechBulls.PersonalMoneyManager.Entity.Budget;
import com.TechBulls.PersonalMoneyManager.enums.CategoryType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.YearMonth;
import java.util.List;

public interface BudgetRepository extends JpaRepository<Budget,Long> {
    Boolean existsByUserIdAndCategoryAndBudgetMonth(Long user_id, CategoryType category, YearMonth budgetMonth);
    List<Budget> findByUserIdAndBudgetMonth(Long user_id, YearMonth budgetMonth);

    Boolean existsByIdAndUserId(Long id, Long userId);

    void deleteByIdAndUserId(Long id, Long userId);

    Boolean existsByIdAndUser_Id(Long id, Long userId);

    void deleteByIdAndUser_Id(Long id, Long userId);

    List<Budget> findTop5ByUser_IdOrderByCreatedAtDesc(Long userId);
}
