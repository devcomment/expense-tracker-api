package com.testfile.demo.service;

import com.testfile.demo.domain.Transaction;
import com.testfile.demo.domain.TransactionType;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class TransactionService {

    private final List<Transaction> transactions = new ArrayList<>();
    private long nextId = 1;

    public Transaction create(TransactionType type, int amount, LocalDate date, String memo) {
        Transaction t = new Transaction(nextId, type, amount, date, memo);
        nextId++;

        transactions.add(t);
        return t;
    }

    public List<Transaction> findAll() {
        return transactions;
    }
}

