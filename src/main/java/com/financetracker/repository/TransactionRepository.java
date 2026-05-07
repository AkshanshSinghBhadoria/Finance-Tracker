package com.financetracker.repository;

import com.financetracker.model.Transaction;
import com.financetracker.model.TransactionType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    // Get all transactions by type (INCOME or EXPENSE)
    List<Transaction> findByType(TransactionType type);

    // Get all transactions by category
    List<Transaction> findByCategoryId(Long categoryId);

    // Get transactions between two dates
    List<Transaction> findByDateBetween(LocalDate startDate, LocalDate endDate);

    // Sum of all amounts by type - custom JPQL query
    @Query("SELECT COALESCE(SUM(t.amount), 0) FROM Transaction t WHERE t.type = :type")
    Double sumByType(@Param("type") TransactionType type);

    // Count total transactions
    @Query("SELECT COUNT(t) FROM Transaction t")
    Long countAllTransactions();
}
