package com.financetracker.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

@Entity
@Table(name = "savings_goals")
public class SavingsGoal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Goal name is required")
    private String name;

    @Positive(message = "Target amount must be positive")
    private Double targetAmount;

    private Double savedAmount = 0.0;

    private String description;

    public SavingsGoal() {}

    @Transient
    public Double getProgressPercent() {
        if (targetAmount == null || targetAmount == 0) return 0.0;
        return Math.min((savedAmount / targetAmount) * 100, 100.0);
    }

    @Transient
    public boolean isCompleted() {
        return savedAmount >= targetAmount;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public Double getTargetAmount() { return targetAmount; }
    public Double getSavedAmount() { return savedAmount; }
    public String getDescription() { return description; }

    public void setId(Long id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setTargetAmount(Double targetAmount) { this.targetAmount = targetAmount; }
    public void setSavedAmount(Double savedAmount) { this.savedAmount = savedAmount; }
    public void setDescription(String description) { this.description = description; }
}