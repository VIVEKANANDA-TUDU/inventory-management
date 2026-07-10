package com.inventory.service;

import com.inventory.entity.Product;
import com.inventory.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.inventory.exception.ResourceNotFoundException;

import java.util.List;
@Service //marks that it contains -the bussiness logic
public class ProductService {

    @Autowired // used for dependency injection
    private ProductRepository productRepository;

    //crud operations
    //creates a new product.
    public Product createProduct(Product product) {
        return productRepository.save(product);
    }
    //returns all products
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }
    // retrieve the product by product id
    public Product getProductById(Long id){
        return productRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Product not found with id: "+ id));
    }

    //update the existing products..
    public Product updateProduct(Long id, Product productDetails){
        Product product = getProductById(id);
        product.setName(productDetails.getName());
        product.setDescription(productDetails.getDescription());
        product.setPrice(productDetails.getPrice());
        product.setQuantity(productDetails.getQuantity());

        return productRepository.save(product);
    }

    //delete product
    public void deleteProduct(Long id){
        Product product=getProductById(id);
        productRepository.delete(product);
    }

    //get all products running low on stock(below threshold)
    public List<Product> getLowStocks(Integer threshold){
        return productRepository.findByQuantityLessThan(threshold);
    }

}
