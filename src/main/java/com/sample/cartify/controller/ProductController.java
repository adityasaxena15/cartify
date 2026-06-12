package com.sample.cartify.controller;

import com.sample.cartify.dto.ProductDTO;
import com.sample.cartify.entity.Product;
import com.sample.cartify.service.ProductService;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService serv;

    @GetMapping
    public  ResponseEntity <List<Product>> getAllProducts() {
        return  ResponseEntity.ok  (serv.getAllProducts());
    }

    @PostMapping
    public ResponseEntity<ProductDTO> addProduct(@Valid @RequestBody ProductDTO p) {
        ProductDTO saved = serv.addProduct(p);
        return ResponseEntity.status(201).body(saved);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductDTO> getById(@PathVariable Long id) {
        Product byid = serv.getById(id);
        if(byid == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(serv.conversion(byid));
    }
//use boleean changed serivce layer to boolean also
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {
        boolean del = serv.deleteById(id);
        if (!del) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/hello")
    public String hello() {
        return "Hello User";
    }
    @PutMapping("/{id}")
    public Product updateProduct(@PathVariable Long id, @RequestBody Product p) {
        return serv.updateProduct(id, p);
    }
    
}
