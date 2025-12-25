package com.emsi.ecommerce.controller;

import com.emsi.ecommerce.dto.ProductDTO;
import com.emsi.ecommerce.entity.ProductEntity;
import com.emsi.ecommerce.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "http://localhost:4200")
public class ProductController {
    
    @Autowired
    private ProductService productService;
    
    @GetMapping
    public ResponseEntity<List<ProductDTO>> list() {
        return ResponseEntity.ok(productService.listDTOs());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<ProductDTO> get(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(productService.getDTO(id));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @GetMapping("/category/{id}")
    public ResponseEntity<List<ProductDTO>> listByCategory(@PathVariable Long id) {
        return ResponseEntity.ok(productService.listDTOsByCategory(id));
    }
    
    @PostMapping
    public ResponseEntity<ProductDTO> create(@RequestBody ProductDTO productDTO) {
        ProductEntity product = productService.createFromDTO(productDTO);
        ProductDTO createdDTO = productService.getDTO(product.getId());
        return ResponseEntity.status(HttpStatus.CREATED).body(createdDTO);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<ProductDTO> update(@PathVariable Long id, @RequestBody ProductDTO productDTO) {
        try {
            productService.updateFromDTO(id, productDTO);
            return ResponseEntity.ok(productService.getDTO(id));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        try {
            productService.delete(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}

