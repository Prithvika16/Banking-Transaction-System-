package com.bank.transaction.controller;

import com.bank.transaction.dto.TransactionDTO;
import com.bank.transaction.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    @PostMapping
    public String createTransaction(@RequestBody TransactionDTO transaction) {
        String data = String.format("Sender: %s, Receiver: %s, Amount: %.2f",
                transaction.getSender(), transaction.getReceiver(), transaction.getAmount());
        return transactionService.processTransaction(data);
    }

    @GetMapping
    public String getStatus() {
        return "Transaction Service is running!";
    }
}
