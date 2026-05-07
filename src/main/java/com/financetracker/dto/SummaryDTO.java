package com.financetracker.dto;

public class SummaryDTO {

    private Double totalIncome;
    private Double totalExpense;
    private Double netBalance;
    private Long totalTransactions;

    public SummaryDTO(Double totalIncome, Double totalExpense, Double netBalance, Long totalTransactions) {
        this.totalIncome = totalIncome;
        this.totalExpense = totalExpense;
        this.netBalance = netBalance;
        this.totalTransactions = totalTransactions;
    }

    public Double getTotalIncome() { return totalIncome; }
    public Double getTotalExpense() { return totalExpense; }
    public Double getNetBalance() { return netBalance; }
    public Long getTotalTransactions() { return totalTransactions; }

    public void setTotalIncome(Double totalIncome) { this.totalIncome = totalIncome; }
    public void setTotalExpense(Double totalExpense) { this.totalExpense = totalExpense; }
    public void setNetBalance(Double netBalance) { this.netBalance = netBalance; }
    public void setTotalTransactions(Long totalTransactions) { this.totalTransactions = totalTransactions; }
}