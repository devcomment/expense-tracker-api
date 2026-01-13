package com.testfile.demo.controller;

import com.testfile.demo.domain.Transaction;
import com.testfile.demo.dto.CreateTransactionRequest;
import com.testfile.demo.service.TransactionService;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @PostMapping
    public Transaction create(@Valid @RequestBody CreateTransactionRequest request) {
        return transactionService.create(
                request.getType(),
                request.getAmount(),
                request.getDate(),
                request.getMemo()
        );
    }

    @GetMapping
    public List<Transaction> findAll() {
        return transactionService.findAll();
    }
}

