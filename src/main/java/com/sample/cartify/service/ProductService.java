package com.sample.cartify.service;

import com.sample.cartify.dto.ProductDTO;
import com.sample.cartify.entity.Product;
import com.sample.cartify.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository repo;

    public List<Product> getAllProducts() {
        return repo.findAll();
    }

    public Product addProduct(Product p) {
        return repo.save(p);
    }

    public Product getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public boolean deleteById(Long id) {
        if (!repo.existsById(id)) {
            return false;
        }

        repo.deleteById(id);
        return true;
    }

    public Product updateProduct(Long id, Product p) {
        Product existing = repo.findById(id).orElse(null);

        if (existing != null) {
            existing.setName(p.getName());
            existing.setPrice(p.getPrice());
            existing.setQuantity(p.getQuantity());
            return repo.save(existing);
        }
        return null;
    }

    public Product getByid(Long id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("product not found"));
    }

    public Product getByPrice(Double price) {
        Product p = repo.findByPrice(price);
        if (p == null) {
            throw new RuntimeException("Product not found with price " + price);
        }

        return p;
    }

    // validation vle code

    Product validateProducts(Product p) {
        if (p.getName() == null || p.getName().isEmpty()) {
            throw new RuntimeException("name cannot be empty");
        }
        if (p.getPrice() == null || p.getPrice() < 0) {
            throw new RuntimeException("price must be pos");
        }
        return p;
    }

    public ProductDTO conversion(Product p) {
        ProductDTO dto = new ProductDTO();

        dto.setName(p.getName());
        dto.setPrice(p.getPrice());

        return dto;
    }

    public ProductDTO addProduct(ProductDTO p) {

        Product product = new Product();

        product.setName(p.getName());
        product.setPrice(p.getPrice());

        Product saved = repo.save(product);

        return conversion(saved);
    }
}



