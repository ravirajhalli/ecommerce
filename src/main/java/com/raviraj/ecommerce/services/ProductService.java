package com.raviraj.ecommerce.services;

import com.raviraj.ecommerce.entities.Product;
import com.raviraj.ecommerce.repositories.ProductRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public Product createProduct(Product product){
        return productRepository.save(product);
    }

    public Product UpdateProduct(Long id, Product product){
        Product existingProduct = productRepository.findById(id)
                .orElseThrow( () -> new RuntimeException("Product not found with id" + id));

        existingProduct.setName(product.getName());
        existingProduct.setDescription(product.getDescription());
        existingProduct.setCategory(product.getCategory());
        existingProduct.setPrice(product.getPrice());
        existingProduct.setStockQuantity(product.getStockQuantity());

        return productRepository.save(existingProduct);
    }

    public List<Product> getProducts(){
        return productRepository.findAll();
    }


    public Product getProductById( Long id){
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id" + id));
    }


    public void deleteProduct(Long id){
        productRepository.deleteById(id);
    }
}
