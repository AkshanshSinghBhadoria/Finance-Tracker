package com.financetracker.service;

import com.financetracker.model.SavingsGoal;
import com.financetracker.repository.SavingsGoalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SavingsGoalService {

    @Autowired
    private SavingsGoalRepository savingsGoalRepository;

    // Create a new goal
    public SavingsGoal createGoal(SavingsGoal goal) {
        goal.setSavedAmount(0.0);
        return savingsGoalRepository.save(goal);
    }

    // Get all goals
    public List<SavingsGoal> getAllGoals() {
        return savingsGoalRepository.findAll();
    }

    // Get goal by ID
    public SavingsGoal getGoalById(Long id) {
        return savingsGoalRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Goal not found with id: " + id));
    }

    // Deposit money into a goal
    public SavingsGoal deposit(Long id, Double amount) {
        if (amount <= 0) {
            throw new RuntimeException("Deposit amount must be greater than 0");
        }

        SavingsGoal goal = getGoalById(id);

        double newSaved = goal.getSavedAmount() + amount;
        // Don't exceed target
        goal.setSavedAmount(Math.min(newSaved, goal.getTargetAmount()));

        return savingsGoalRepository.save(goal);
    }

    // Get only active (incomplete) goals
    public List<SavingsGoal> getActiveGoals() {
        return savingsGoalRepository.findActiveGoals();
    }

    // Get completed goals
    public List<SavingsGoal> getCompletedGoals() {
        return savingsGoalRepository.findCompletedGoals();
    }

    // Delete a goal
    public void deleteGoal(Long id) {
        if (!savingsGoalRepository.existsById(id)) {
            throw new RuntimeException("Goal not found with id: " + id);
        }
        savingsGoalRepository.deleteById(id);
    }
}
