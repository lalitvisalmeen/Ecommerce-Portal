package com.project.ecommerce.service;

import com.project.ecommerce.dto.ProductSearchDto;
import com.project.ecommerce.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.math.BigDecimal;
import java.util.List;

public interface ProductService {

    Page<Product> findAllProducts(Pageable pageable);

    Product findProductById(int id);

    Page<Product> findByCategoryId(int id, Pageable pageable);

    Page<Product> searchByProductName(String name, Pageable pageable);

    Page<Product> searchProducts(String productName, String categoryName, BigDecimal maxPrice, Boolean inStock, Pageable pageable);

}
