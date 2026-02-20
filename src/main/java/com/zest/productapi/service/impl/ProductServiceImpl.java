package com.zest.productapi.service.impl;

import com.zest.productapi.dto.*;
import com.zest.productapi.entity.Item;
import com.zest.productapi.entity.Product;
import com.zest.productapi.exception.ResourceNotFoundException;
import com.zest.productapi.mapper.ProductMapper;
import com.zest.productapi.repository.ProductRepository;
import com.zest.productapi.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    @Override
    public ProductResponseDTO createProduct(ProductRequestDTO dto) {

        Product product = Product.builder()
                .productName(dto.getProductName())
                .createdBy("SYSTEM")
                .createdOn(LocalDateTime.now())
                .build();

        if (dto.getItems() != null) {

            List<Item> items = dto.getItems().stream()
                    .map(itemDto -> {
                        Item item = Item.builder()
                                .quantity(itemDto.getQuantity())
                                .build();
                        item.setProduct(product);
                        return item;
                    })
                    .toList();

            product.setItems(items);
        }

        return ProductMapper.toDTO(productRepository.save(product));
    }

    @Override
    public ProductResponseDTO getProductById(Integer id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        return ProductMapper.toDTO(product);
    }

    @Override
    public Page<ProductResponseDTO> getAllProducts(int page, int size) {

        Pageable pageable = PageRequest.of(page, size, Sort.by("createdOn").descending());

        return productRepository.findAll(pageable)
                .map(ProductMapper::toDTO);
    }

    @Override
    public ProductResponseDTO updateProduct(Integer id, ProductRequestDTO dto) {

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        product.setProductName(dto.getProductName());
        product.setModifiedBy("SYSTEM");
        product.setModifiedOn(LocalDateTime.now());

        return ProductMapper.toDTO(productRepository.save(product));
    }

    @Override
    public void deleteProduct(Integer id) {

        if (!productRepository.existsById(id)) {
            throw new ResourceNotFoundException("Product not found");
        }

        productRepository.deleteById(id);
    }


    @Override
    public List<ItemResponseDTO> getItemsByProductId(Integer productId) {

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        return product.getItems()
                .stream()
                .map(ProductMapper::toItemDTO)
                .toList();
    }

}
