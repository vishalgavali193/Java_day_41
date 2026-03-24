package com.example.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.model.Product;
import com.example.repository.ProductDAO;

@Service
public class ProductService {

    @Autowired
    private ProductDAO dao;

    public Product addProduct(Product p) {
        return dao.save(p);
    }

    public List<Product> getAllProducts() {
        return dao.findAll();
    }

    public Product getProductById(int id) {
        Optional<Product> p = dao.findById(id);
        return p.orElse(null);
    }

    public void deleteProduct(int id) {
        dao.deleteById(id);
    }
}