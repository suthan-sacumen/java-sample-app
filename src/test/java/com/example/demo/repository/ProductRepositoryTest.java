package com.example.demo.repository;

import com.example.demo.model.Product;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import java.math.BigDecimal;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class ProductRepositoryTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private ProductRepository productRepository;

    @Test
    void shouldSaveAndFindProduct() {
        Product product = new Product();
        product.setName("Laptop");
        product.setPrice(new BigDecimal("999.99"));
        product.setCategory("Electronics");

        Product savedProduct = productRepository.save(product);

        assertThat(savedProduct.getId()).isNotNull();
        assertThat(savedProduct.getName()).isEqualTo("Laptop");

        entityManager.flush();
        entityManager.clear();

        Optional<Product> found = productRepository.findById(savedProduct.getId());
        assertThat(found).isPresent();
        assertThat(found.get().getPrice()).isEqualByComparingTo(new BigDecimal("999.99"));
    }

    @Test
    void shouldReturnEmptyWhenProductNotFound() {
        Optional<Product> result = productRepository.findById(999L);
        assertThat(result).isEmpty();
    }

    @Test
    void shouldDeleteProduct() {
        Product product = new Product();
        product.setName("Tablet");
        product.setPrice(new BigDecimal("299.99"));
        product.setCategory("Electronics");

        Product saved = entityManager.persistAndFlush(product);
        productRepository.deleteById(saved.getId());

        Optional<Product> afterDelete = productRepository.findById(saved.getId());
        assertThat(afterDelete).isEmpty();
    }
}