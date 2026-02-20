package com.zest.productapi.integration;

import com.zest.productapi.entity.Product;
import com.zest.productapi.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
class ProductIntegrationTest {

    @Autowired
    private ProductRepository repository;

    @Test
    void testSaveProduct() {

        Product product = Product.builder()
                .productName("Integration")
                .createdBy("test")
                .createdOn(LocalDateTime.now())
                .build();

        Product saved = repository.save(product);

        assertNotNull(saved.getId());
    }
}
