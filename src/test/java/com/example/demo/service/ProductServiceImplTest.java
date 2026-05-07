package com.example.demo.service;

import com.example.demo.exception.ProductNotFoundException;
import com.example.demo.model.Product;
import com.example.demo.repository.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceImplTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductServiceImpl productService;

    private Product product;

    @BeforeEach
    void setUp() {
        product = new Product(1L, "Test Product", "Description", BigDecimal.valueOf(29.99));
    }

    @Test
    void testGetProductById_WhenProductExists_ReturnsProduct() {
        when(productRepository.findById(1L)).thenReturn(Optional.of(product));

        Optional<Product> result = productService.getProductById(1L);

        assertTrue(result.isPresent());
        assertEquals(product, result.get());
        verify(productRepository, times(1)).findById(1L);
    }

    @Test
    void testGetProductById_WhenProductDoesNotExist_ReturnsEmptyOptional() {
        when(productRepository.findById(1L)).thenReturn(Optional.empty());

        Optional<Product> result = productService.getProductById(1L);

        assertFalse(result.isPresent());
        verify(productRepository, times(1)).findById(1L);
    }

    @Test
    void testGetAllProducts_ReturnsListOfProducts() {
        List<Product> products = Arrays.asList(product, new Product(2L, "Product 2", "Desc 2", BigDecimal.TEN));
        when(productRepository.findAll()).thenReturn(products);

        List<Product> result = productService.getAllProducts();

        assertEquals(2, result.size());
        assertSame(products, result);
        verify(productRepository, times(1)).findAll();
    }

    @Test
    void testCreateProduct_SavesAndReturnsProduct() {
        Product newProduct = new Product(null, "New Product", "New Description", BigDecimal.valueOf(49.99));
        when(productRepository.save(any(Product.class))).thenReturn(product);

        Product created = productService.createProduct(newProduct);

        assertNotNull(created);
        assertEquals("Test Product", created.getName());
        verify(productRepository, times(1)).save(newProduct);
    }

    @Test
    void testUpdateProduct_ExistingProduct_UpdatesFieldsAndReturnsUpdated() {
        Product existing = new Product(1L, "Old Name", "Old Desc", BigDecimal.ONE);
        Product updatedDetails = new Product(1L, "Updated Name", "Updated Desc", BigDecimal.TEN);
        when(productRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(productRepository.save(any(Product.class))).thenReturn(updatedDetails);

        Product result = productService.updateProduct(1L, updatedDetails);

        assertNotNull(result);
        assertEquals("Updated Name", result.getName());
        verify(productRepository).findById(1L);
        verify(productRepository).save(existing);
    }

    @Test
    void testUpdateProduct_ProductNotFound_ThrowsException() {
        Product updatedDetails = new Product(1L, "Updated Name", "Updated Desc", BigDecimal.TEN);
        when(productRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ProductNotFoundException.class, () -> productService.updateProduct(1L, updatedDetails));
        verify(productRepository, never()).save(any());
    }

    @Test
    void testDeleteProduct_ExistingId_DeletesSuccessfully() {
        when(productRepository.existsById(1L)).thenReturn(true);
        doNothing().when(productRepository).deleteById(1L);

        productService.deleteProduct(1L);

        verify(productRepository).existsById(1L);
        verify(productRepository).deleteById(1L);
    }

    @Test
    void testDeleteProduct_NonExistingId_ThrowsException() {
        when(productRepository.existsById(1L)).thenReturn(false);

        assertThrows(ProductNotFoundException.class, () -> productService.deleteProduct(1L));
        verify(productRepository, never()).deleteById(any());
    }
}