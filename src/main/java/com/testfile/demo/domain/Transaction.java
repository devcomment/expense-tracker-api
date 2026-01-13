package com.testfile.demo.domain;

import  java.time.LocalDate;

public class Transaction {

    private Long id;
    private TransactionType type;
    private int amount;
    private LocalDate date;
    private String memo;

    public Transaction(
            Long id,
            TransactionType type,
            int amount,
            LocalDate date,
            String memo
    ) {
        this.id = id;
        this.type = type;
        this.amount = amount;
        this.date = date;
        this.memo = memo;

    }

    public Long getId() {
        return id;

    }

    public TransactionType getType() {
        return type;
    }

    public int getAmount() {
        return amount;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getMemo() {
        return memo;
    }
}
