package com.example.financemanagement.controller;

import com.example.financemanagement.dto.TransactionDTO;
import com.example.financemanagement.service.TransactionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {
    private  final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @GetMapping("/all")
   public  ResponseEntity<List<TransactionDTO>>getAllTransactions(){
        List<TransactionDTO> transactions= transactionService.getAllTransactions();
        return ResponseEntity.ok(transactions);

    }


    @PostMapping("/create")
    public ResponseEntity<TransactionDTO> createTransaction( @RequestBody TransactionDTO transactionDTO){
        transactionService.createTransaction(transactionDTO);
        return ResponseEntity.ok(transactionDTO);


    }
    @PutMapping("/update/{id}")
    public ResponseEntity<TransactionDTO> updateTransaction(
            @PathVariable Long id,
            @RequestBody TransactionDTO transactionDTO) {

        TransactionDTO updatedTransaction = transactionService.updateTransaction(id, transactionDTO);
        return ResponseEntity.ok(updatedTransaction);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteTransaction(@PathVariable Long id) {
        transactionService.deleteTransaction(id);
        return ResponseEntity.noContent().build(); // HTTP 204 No Content
    }



}
