package com.example.demo.service;

import com.example.demo.dto.*;
import java.util.List;
import com.example.demo.dto.CategoryDTO;
import com.example.demo.dto.ProductDTO;
import com.example.demo.dto.ProductRequest;

public interface ProductService {
    List<CategoryDTO> getAllCategories();

    List<ProductDTO> getAllProducts();

    ProductDTO getProductById(Long id);

    ProductDTO createProduct(ProductRequest request);

    ProductDTO updateProduct(Long id, ProductRequest request);

    void deleteProduct(Long id);
}
