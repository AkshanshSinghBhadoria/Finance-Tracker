package com.financetracker.service;

import com.financetracker.dto.SummaryDTO;
import com.financetracker.model.Category;
import com.financetracker.model.Transaction;
import com.financetracker.model.TransactionType;
import com.financetracker.repository.CategoryRepository;
import com.financetracker.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class TransactionService {

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    // Add a new transaction
    public Transaction addTransaction(Transaction transaction, Long categoryId) {
        if (categoryId != null) {
            Category category = categoryRepository.findById(categoryId)
                    .orElseThrow(() -> new RuntimeException("Category not found with id: " + categoryId));
            transaction.setCategory(category);
        }
        return transactionRepository.save(transaction);
    }

    // Get all transactions
    public List<Transaction> getAllTransactions() {
        return transactionRepository.findAll();
    }

    // Get transaction by ID
    public Transaction getTransactionById(Long id) {
        return transactionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transaction not found with id: " + id));
    }

    // Delete a transaction
    public void deleteTransaction(Long id) {
        if (!transactionRepository.existsById(id)) {
            throw new RuntimeException("Transaction not found with id: " + id);
        }
        transactionRepository.deleteById(id);
    }

    // Get transactions by type
    public List<Transaction> getByType(TransactionType type) {
        return transactionRepository.findByType(type);
    }

    // Get transactions by category
    public List<Transaction> getByCategory(Long categoryId) {
        return transactionRepository.findByCategoryId(categoryId);
    }

    // Get transactions between dates
    public List<Transaction> getByDateRange(LocalDate start, LocalDate end) {
        return transactionRepository.findByDateBetween(start, end);
    }

    // Get financial summary
    public SummaryDTO getSummary() {
        Double totalIncome = transactionRepository.sumByType(TransactionType.INCOME);
        Double totalExpense = transactionRepository.sumByType(TransactionType.EXPENSE);
        Double netBalance = totalIncome - totalExpense;
        Long count = transactionRepository.countAllTransactions();

        return new SummaryDTO(totalIncome, totalExpense, netBalance, count);
    }
}
