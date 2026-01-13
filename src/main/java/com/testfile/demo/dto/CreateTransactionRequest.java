package com.testfile.demo.dto;

import com.testfile.demo.domain.TransactionType;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;


import java.time.LocalDate;

public class CreateTransactionRequest {

    @NotNull
    private TransactionType type;

    @Min(1)
    private int amount;
    @NotNull
    private LocalDate date;

    private String memo;

    public  CreateTransactionRequest() {
    }

    public void setType(TransactionType type) {
        this.type = type;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public  void setMemo(String memo) {
        this.memo = memo;
    }

    public TransactionType getType() {
        return type;
    }

    public int getAmount() {
        return amount;
    }

    public  LocalDate getDate() {
        return date;
    }

    public String getMemo() {
        return memo;
    }
}
