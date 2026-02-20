package com.zest.productapi.service;

import com.zest.productapi.dto.ProductRequestDTO;
import com.zest.productapi.entity.Product;
import com.zest.productapi.repository.ProductRepository;
import com.zest.productapi.service.impl.ProductServiceImpl;
import org.junit.jupiter.api.*;
import org.mockito.*;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductServiceImpl productService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetProductById() {

        Product product = Product.builder()
                .id(1)
                .productName("Test Product")
                .build();

        when(productRepository.findById(1))
                .thenReturn(Optional.of(product));

        var response = productService.getProductById(1);

        assertEquals("Test Product", response.getProductName());
    }
}
