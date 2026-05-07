package com.financetracker.repository;

import com.financetracker.model.SavingsGoal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SavingsGoalRepository extends JpaRepository<SavingsGoal, Long> {

    // Find all completed goals (savedAmount >= targetAmount)
    @Query("SELECT g FROM SavingsGoal g WHERE g.savedAmount >= g.targetAmount")
    List<SavingsGoal> findCompletedGoals();

    // Find all incomplete goals
    @Query("SELECT g FROM SavingsGoal g WHERE g.savedAmount < g.targetAmount")
    List<SavingsGoal> findActiveGoals();
}
