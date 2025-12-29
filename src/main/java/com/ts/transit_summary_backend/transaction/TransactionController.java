package com.ts.transit_summary_backend.transaction;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

//every method returns domain object instead of view
//Spring MVC controller
@RestController
@RequestMapping(path = "api/v1/transaction")
public class TransactionController {
    private final TransactionService transactionService;

    @Autowired
    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @GetMapping
    public List<Transaction> getTransactions(
            @RequestParam(required = false) String service_provider){
        if(service_provider !=null ){
            return transactionService.getTransactionsFromServiceProvider(service_provider);
        }
        return transactionService.getTransactions();
    }

    @PostMapping
    public ResponseEntity<Transaction> addTransaction(@RequestBody Transaction transaction){
        Transaction createdTransaction = transactionService.addTransaction(transaction);
        return new ResponseEntity<>(createdTransaction, HttpStatus.CREATED);
    }

    @PostMapping(value = "/upload", consumes = {"multipart/form-data"})
    //RequestPart used because a file used
    public ResponseEntity<Integer> uploadTransactions(
            @RequestPart("file") MultipartFile file) throws IOException {
        return ResponseEntity.ok(transactionService.uploadTransactions(file));
    }

    @PutMapping
    public ResponseEntity<Transaction> updateTransaction(@RequestBody Transaction transaction){
        Transaction resultTransaction = transactionService.updateTransaction(transaction);
        if (resultTransaction!=null){
            return new ResponseEntity<>(resultTransaction, HttpStatus.OK);
        }
        else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/{transactionSeq}")
    public ResponseEntity<String> deleteTransaction(@PathVariable("transactionSeq") Integer transactionSeq){
        transactionService.deleteTransaction(transactionSeq);
        return new  ResponseEntity<>("Transaction deleted successfully", HttpStatus.OK);
    }
}
