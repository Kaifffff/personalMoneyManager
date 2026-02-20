package com.TechBulls.PersonalMoneyManager.repository;

import com.TechBulls.PersonalMoneyManager.Entity.Expense;
import com.TechBulls.PersonalMoneyManager.dto.ExpenseResponse;
import com.TechBulls.PersonalMoneyManager.enums.CategoryType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Collection;
import java.util.List;

@Repository
public interface ExpenseRepository extends JpaRepository<Expense, Long> {
    List<Expense> findAllByCategory(CategoryType category);

    List<Expense> findByExpenseDateBetweenOrderByExpenseDateDesc(LocalDate startDate, LocalDate endDate);

    List<Expense> findAllByOrderByExpenseDateDesc();

    @Query("""
        SELECT COALESCE(SUM(e.amount), 0)
        FROM Expense e
        WHERE e.user.id = :userId
          AND e.category = :category
          AND e.expenseDate BETWEEN :startDate AND :endDate
    """)
    BigDecimal getTotalSpentForCategoryAndMonth(
            @Param("userId") Long userId,
            @Param("category") CategoryType category,
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate
    );

    @Query("""
    SELECT COALESCE(SUM(e.amount), 0)
    FROM Expense e
    WHERE e.user.id = :userId
      AND e.category = :category
""")
    BigDecimal getTotalSpentByUserAndCategory(
            @Param("userId") Long userId,
            @Param("category") CategoryType category
    );


    Boolean existsByIdAndUser_Id(Long id, Long userId);

    List<Expense> findAllByUser_IdAndCategory(Long userId, CategoryType category);

    List<Expense> findByUser_IdAndExpenseDateBetweenOrderByExpenseDateDesc(Long userId, LocalDate startDate, LocalDate endDate);

    Boolean existsByUser_Id(Long userId);

    List<Expense> findAllByUser_IdOrderByExpenseDateDesc(Long userId);

    List<Expense> findByUser_IdAndCategoryAndExpenseDateBetweenOrderByExpenseDateDesc(Long userId, CategoryType category, LocalDate start, LocalDate end);

    List<Expense> findByUser_Id(Long userId);

    List<Expense> findTop5ByUser_IdOrderByCreatedAtDesc(Long userId);
}
