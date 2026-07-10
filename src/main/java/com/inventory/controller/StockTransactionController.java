package com.inventory.controller;

import com.inventory.entity.StockTransaction;
import com.inventory.service.StockTransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
public class StockTransactionController {

    @Autowired
    private StockTransactionService stockTransactionService;

    // record a stock movement for a product
    @PostMapping("/product/{productId}")
    public ResponseEntity<StockTransaction> recordTransaction(
            @PathVariable Long productId,
            @RequestBody StockTransaction transaction) {
        StockTransaction saved = stockTransactionService.recordTransaction(productId, transaction);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    // get all transactions for a specific product
    @GetMapping("/product/{productId}")
    public ResponseEntity<List<StockTransaction>> getByProduct(@PathVariable Long productId) {
        return ResponseEntity.ok(stockTransactionService.getTransactionsByProduct(productId));
    }

    // get all transactions
    @GetMapping
    public ResponseEntity<List<StockTransaction>> getAll() {
        return ResponseEntity.ok(stockTransactionService.getAllTransactions());
    }
}