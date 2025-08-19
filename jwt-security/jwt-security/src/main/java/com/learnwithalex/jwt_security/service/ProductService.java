package com.learnwithalex.jwt_security.service;

import com.learnwithalex.jwt_security.model.Product;
import com.learnwithalex.jwt_security.repository.ProductRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    //get all products
    public List<Product> getAllProducts(){
        return productRepository.findAll();
    }
    //get product by id
    public Optional<Product> getProductById(Long id){
        return productRepository.findById(id);
    }
    //save/update product
    public Product saveProduct(Product product){
        return productRepository.save(product);
    }
    //delete product
    public void deleteById(Long id){
        if(productRepository.existsById(id)){
            productRepository.deleteById(id);
        }else {
            throw new EntityNotFoundException("Product with id" + id + " not found");

        }

    }
}
