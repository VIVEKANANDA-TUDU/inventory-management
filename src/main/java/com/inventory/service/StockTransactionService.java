package com.inventory.service;

import com.inventory.exception.InsufficientStockException;
import com.inventory.entity.Product;
import com.inventory.entity.StockTransaction;
import com.inventory.entity.TransactionType;
import com.inventory.exception.ResourceNotFoundException;
import com.inventory.repository.ProductRepository;
import com.inventory.repository.StockTransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class StockTransactionService {

    @Autowired
    private StockTransactionRepository stockTransactionRepository;

    @Autowired
    private ProductRepository productRepository;

    @Transactional
    public StockTransaction recordTransaction(Long productId, StockTransaction transaction) {
        // 1. Find the product this transaction is for
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + productId));

        // 2. Apply the stock movement to the product's quantity
        if (transaction.getType() == TransactionType.STOCK_IN) {
            product.setQuantity(product.getQuantity() + transaction.getQuantity());
        } else if (transaction.getType() == TransactionType.STOCK_OUT) {
            // business rule: can't remove more stock than exists
            if (product.getQuantity() < transaction.getQuantity()) {
                throw new InsufficientStockException("Insufficient stock. Available: "
                        + product.getQuantity() + ", Requested: " + transaction.getQuantity());
            }
            product.setQuantity(product.getQuantity() - transaction.getQuantity());
        }

        // 3. Save the updated product quantity
        productRepository.save(product);

        // 4. Complete and save the transaction record
        transaction.setProduct(product);
        transaction.setTransactionDate(LocalDateTime.now());
        return stockTransactionRepository.save(transaction);
    }

    public List<StockTransaction> getTransactionsByProduct(Long productId) {
        return stockTransactionRepository.findByProductId(productId);
    }

    public List<StockTransaction> getAllTransactions() {
        return stockTransactionRepository.findAll();
    }
}