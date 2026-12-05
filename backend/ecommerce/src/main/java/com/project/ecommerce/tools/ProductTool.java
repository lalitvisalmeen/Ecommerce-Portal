package com.project.ecommerce.tools;

import com.project.ecommerce.dto.ProductSearchDto;
import com.project.ecommerce.entity.Product;
import com.project.ecommerce.service.ProductService;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Component
public class ProductTool {

    private final ProductService productService;

    public ProductTool(ProductService productService){
        this.productService = productService;
    }

    @Tool(description = """
            Search the active product catalogue using optional product name, category name, maximum price, and stock availability preference.
            
            Use categoryName when customers want to browse or discover products by category (e.g., "Show me books" or "Find coffee mugs").

            Use productName when customers search for a specific product (e.g., "Find Clean Code").

            Both parameters can be provided when the customer specifies a product within a category. Response contains a maximum of 10 matching products along with the total.

            Use this tool for customer-facing product discovery, filtering, and comparison, not internal inventory analysis.
            """)
    public Map<String, Object> searchProducts(String productName, String categoryName, BigDecimal maxPrice, Boolean inStock){

        //TODO use streams
//        return productResults.stream()
//                .map(product -> new ProductSearchDto(
//                        product.getName(),
//                        product.getDescription(),
//                        product.getUnitPrice(),
//                        product.getImageUrl(),
//                        product.getUnitsInStock()))
//                .toList();
        System.out.println("===== Product Search Tool Invoked =====");
        System.out.println("Name: " + productName);
        System.out.println("Category Name: " + categoryName);
        System.out.println("Max Price: " + maxPrice);
        System.out.println("In Stock: " + inStock);
        System.out.println("Tool call has been initiated");

        // make sure we are returning top 10 products rather than sending all the products to our model.
        Pageable pageable = PageRequest.of(
                0, 10,
                Sort.by("unitPrice").ascending()
                        .and(Sort.by("id").ascending())
        );

        Page<Product> productPage =  this.productService.searchProducts(productName, categoryName, maxPrice, inStock, pageable);

        List<Product> productResults = productPage.getContent();
        // now we need to send the response back to model with the desired data not all data of a product
        List<ProductSearchDto> finalProductResults = new ArrayList<>();
        for(Product product : productResults){
            finalProductResults.add(new ProductSearchDto(product.getName(),
                    product.getDescription(),
                    product.getUnitPrice(),
                    product.getImageUrl(),
                    product.getUnitsInStock()));
        }
        System.out.println("Total matching products: " + productPage.getTotalElements());

        System.out.println("Products retrieved from DB: " + productPage.getContent().size());

        System.out.println("Products sent to LLM: " + finalProductResults.size());

        return Map.of(
                "totalMatches", productPage.getTotalElements(),
                "returnedCount", finalProductResults.size(),
                "hasMore", productPage.hasNext(),
                "products", finalProductResults
        );
    }
}
