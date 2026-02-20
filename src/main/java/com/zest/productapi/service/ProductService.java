package com.zest.productapi.service;

import com.zest.productapi.dto.*;
import org.springframework.data.domain.Page;

import java.util.List;

public interface ProductService {

    ProductResponseDTO createProduct(ProductRequestDTO dto);

    ProductResponseDTO getProductById(Integer id);

    Page<ProductResponseDTO> getAllProducts(int page, int size);

    ProductResponseDTO updateProduct(Integer id, ProductRequestDTO dto);

    void deleteProduct(Integer id);

    List<ItemResponseDTO> getItemsByProductId(Integer productId);

}
