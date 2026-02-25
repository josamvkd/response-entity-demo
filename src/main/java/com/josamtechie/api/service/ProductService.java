package com.josamtechie.api.service;

import com.josamtechie.api.model.Product;
import com.josamtechie.api.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService
{
    private final ProductRepository repository;

    public ProductService(ProductRepository repository)
    {
        this.repository = repository;
    }

    public Product saveProduct(Product product)
    {
        return repository.save(product);
    }

    public List<Product> findAll()
    {
        return repository.findAll();
    }

    public Optional<Product> findById(Long id)
    {
        return repository.findById(id);
    }

    public Optional<Product> updateProduct(Long id, Product product)
    {
        return repository.findById(id).map(existing -> {
            existing.setName(product.getName());
            existing.setDescription(product.getDescription());
            existing.setPrice(product.getPrice());
            existing.setStock(product.getStock());
            return repository.save(existing);
        });
    }

    public boolean deleteProduct(Long id)
    {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }

}
