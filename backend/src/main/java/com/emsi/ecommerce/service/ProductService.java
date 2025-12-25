package com.emsi.ecommerce.service;

import com.emsi.ecommerce.dto.ProductDTO;
import com.emsi.ecommerce.entity.CategoryEntity;
import com.emsi.ecommerce.entity.ProductEntity;
import com.emsi.ecommerce.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ProductService {
    
    @Autowired
    private ProductRepository productRepository;
    
    @Autowired
    private CategoryService categoryService;
    
    public ProductEntity create(ProductEntity p) {
        return productRepository.save(p);
    }
    
    public ProductEntity createFromDTO(ProductDTO dto) {
        ProductEntity product = new ProductEntity();
        product.setName(dto.getName());
        product.setPrice(dto.getPrice());
        product.setStock(dto.getStock());
        if (dto.getCategoryId() != null) {
            CategoryEntity category = categoryService.get(dto.getCategoryId());
            product.setCategory(category);
        }
        return productRepository.save(product);
    }
    
    public ProductEntity update(Long id, ProductEntity p) {
        Optional<ProductEntity> existingProduct = productRepository.findById(id);
        if (existingProduct.isPresent()) {
            ProductEntity product = existingProduct.get();
            product.setName(p.getName());
            product.setPrice(p.getPrice());
            product.setStock(p.getStock());
            product.setCategory(p.getCategory());
            return productRepository.save(product);
        }
        throw new RuntimeException("Product not found with id: " + id);
    }
    
    public ProductEntity updateFromDTO(Long id, ProductDTO dto) {
        Optional<ProductEntity> existingProduct = productRepository.findById(id);
        if (existingProduct.isPresent()) {
            ProductEntity product = existingProduct.get();
            product.setName(dto.getName());
            product.setPrice(dto.getPrice());
            product.setStock(dto.getStock());
            if (dto.getCategoryId() != null) {
                CategoryEntity category = categoryService.get(dto.getCategoryId());
                product.setCategory(category);
            }
            return productRepository.save(product);
        }
        throw new RuntimeException("Product not found with id: " + id);
    }
    
    public void delete(Long id) {
        productRepository.deleteById(id);
    }
    
    public ProductEntity get(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
    }
    
    public ProductDTO getDTO(Long id) {
        ProductEntity product = get(id);
        return toDTO(product);
    }
    
    public List<ProductEntity> list() {
        return productRepository.findAll();
    }
    
    public List<ProductDTO> listDTOs() {
        return list().stream().map(this::toDTO).collect(Collectors.toList());
    }
    
    public List<ProductEntity> listByCategory(Long categoryId) {
        return productRepository.findByCategory_Id(categoryId);
    }
    
    public List<ProductDTO> listDTOsByCategory(Long categoryId) {
        return listByCategory(categoryId).stream().map(this::toDTO).collect(Collectors.toList());
    }
    
    private ProductDTO toDTO(ProductEntity product) {
        ProductDTO dto = new ProductDTO();
        dto.setId(product.getId());
        dto.setName(product.getName());
        dto.setPrice(product.getPrice());
        dto.setStock(product.getStock());
        if (product.getCategory() != null) {
            dto.setCategoryId(product.getCategory().getId());
        }
        return dto;
    }
}

