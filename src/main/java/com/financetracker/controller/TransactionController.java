package com.financetracker.controller;

import com.financetracker.dto.SummaryDTO;
import com.financetracker.model.Transaction;
import com.financetracker.model.TransactionType;
import com.financetracker.service.TransactionService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    // POST /api/transactions?categoryId=1
    @PostMapping
    public ResponseEntity<Transaction> addTransaction(
            @Valid @RequestBody Transaction transaction,
            @RequestParam(required = false) Long categoryId) {

        Transaction saved = transactionService.addTransaction(transaction, categoryId);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // GET /api/transactions
    @GetMapping
    public ResponseEntity<List<Transaction>> getAllTransactions(
            @RequestParam(required = false) TransactionType type,
            @RequestParam(required = false) Long categoryId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {

        List<Transaction> transactions;

        if (type != null) {
            transactions = transactionService.getByType(type);
        } else if (categoryId != null) {
            transactions = transactionService.getByCategory(categoryId);
        } else if (startDate != null && endDate != null) {
            transactions = transactionService.getByDateRange(startDate, endDate);
        } else {
            transactions = transactionService.getAllTransactions();
        }

        return ResponseEntity.ok(transactions);
    }

    // GET /api/transactions/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Transaction> getTransactionById(@PathVariable Long id) {
        return ResponseEntity.ok(transactionService.getTransactionById(id));
    }

    // DELETE /api/transactions/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteTransaction(@PathVariable Long id) {
        transactionService.deleteTransaction(id);
        return ResponseEntity.ok("Transaction deleted successfully");
    }

    // GET /api/transactions/summary
    @GetMapping("/summary")
    public ResponseEntity<SummaryDTO> getSummary() {
        return ResponseEntity.ok(transactionService.getSummary());
    }
}
