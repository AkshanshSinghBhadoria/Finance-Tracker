package com.financetracker.controller;

import com.financetracker.model.SavingsGoal;
import com.financetracker.service.SavingsGoalService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/goals")
public class SavingsGoalController {

    @Autowired
    private SavingsGoalService savingsGoalService;

    // POST /api/goals
    @PostMapping
    public ResponseEntity<SavingsGoal> createGoal(@Valid @RequestBody SavingsGoal goal) {
        return ResponseEntity.status(HttpStatus.CREATED).body(savingsGoalService.createGoal(goal));
    }

    // GET /api/goals
    @GetMapping
    public ResponseEntity<List<SavingsGoal>> getAllGoals(
            @RequestParam(required = false) String status) {

        List<SavingsGoal> goals;
        if ("active".equalsIgnoreCase(status)) {
            goals = savingsGoalService.getActiveGoals();
        } else if ("completed".equalsIgnoreCase(status)) {
            goals = savingsGoalService.getCompletedGoals();
        } else {
            goals = savingsGoalService.getAllGoals();
        }
        return ResponseEntity.ok(goals);
    }

    // GET /api/goals/{id}
    @GetMapping("/{id}")
    public ResponseEntity<SavingsGoal> getGoalById(@PathVariable Long id) {
        return ResponseEntity.ok(savingsGoalService.getGoalById(id));
    }

    // PUT /api/goals/{id}/deposit
    @PutMapping("/{id}/deposit")
    public ResponseEntity<SavingsGoal> deposit(
            @PathVariable Long id,
            @RequestBody Map<String, Double> body) {

        Double amount = body.get("amount");
        if (amount == null) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.ok(savingsGoalService.deposit(id, amount));
    }

    // DELETE /api/goals/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteGoal(@PathVariable Long id) {
        savingsGoalService.deleteGoal(id);
        return ResponseEntity.ok("Goal deleted successfully");
    }
}
