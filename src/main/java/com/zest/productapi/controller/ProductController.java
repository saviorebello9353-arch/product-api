package com.zest.productapi.controller;

import com.zest.productapi.dto.*;
import com.zest.productapi.service.ProductService;
import com.zest.productapi.util.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping
    public ApiResponse<ProductResponseDTO> createProduct(
            @Valid @RequestBody ProductRequestDTO dto) {

        return new ApiResponse<>(
                true,
                "Product created successfully",
                productService.createProduct(dto)
        );
    }

    @GetMapping("/{id}")
    public ApiResponse<ProductResponseDTO> getProduct(@PathVariable Integer id) {

        return new ApiResponse<>(
                true,
                "Product fetched successfully",
                productService.getProductById(id)
        );
    }

    @GetMapping
    public ApiResponse<Page<ProductResponseDTO>> getAllProducts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        return new ApiResponse<>(
                true,
                "Products fetched successfully",
                productService.getAllProducts(page, size)
        );
    }

    @PutMapping("/{id}")
    public ApiResponse<ProductResponseDTO> updateProduct(
            @PathVariable Integer id,
            @Valid @RequestBody ProductRequestDTO dto) {

        return new ApiResponse<>(
                true,
                "Product updated successfully",
                productService.updateProduct(id, dto)
        );
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteProduct(@PathVariable Integer id) {

        productService.deleteProduct(id);

        return new ApiResponse<>(
                true,
                "Product deleted successfully",
                null
        );
    }

    @GetMapping("/{id}/items")
    public ApiResponse<List<ItemResponseDTO>> getItems(@PathVariable Integer id) {

        return new ApiResponse<>(
                true,
                "Items fetched successfully",
                productService.getItemsByProductId(id)
        );
    }

}
