package com.zest.productapi.mapper;

import com.zest.productapi.dto.*;
import com.zest.productapi.entity.*;

import java.util.stream.Collectors;

public class ProductMapper {

    public static ProductResponseDTO toDTO(Product product) {
        return ProductResponseDTO.builder()
                .id(product.getId())
                .productName(product.getProductName())
                .createdBy(product.getCreatedBy())
                .createdOn(product.getCreatedOn())
                .modifiedBy(product.getModifiedBy())
                .modifiedOn(product.getModifiedOn())
                .items(product.getItems() != null ?
                        product.getItems()
                                .stream()
                                .map(ProductMapper::toItemDTO)
                                .collect(Collectors.toList())
                        : null)
                .build();
    }

    public static ItemResponseDTO toItemDTO(Item item) {
        return ItemResponseDTO.builder()
                .id(item.getId())
                .quantity(item.getQuantity())
                .build();
    }
}
