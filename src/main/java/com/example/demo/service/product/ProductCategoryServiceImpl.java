package com.example.demo.service.product;

import com.example.demo.dto.ProductCategoryCreateRequest;
import com.example.demo.dto.ProductCategoryDto;
import com.example.demo.dto.ProductCategoryUpdateRequest;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.model.ProductCategory;
import com.example.demo.repository.ProductCategoryRepository;
import com.example.demo.mapper.ProductCategoryMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service implementation for managing product categories.
 * Provides CRUD operations with validation and transactional support.
 */
@Service
@Transactional
public class ProductCategoryServiceImpl implements ProductCategoryService {

    private static final Logger log = LoggerFactory.getLogger(ProductCategoryServiceImpl.class);

    private final ProductCategoryRepository categoryRepository;
    private final ProductCategoryMapper categoryMapper;

    public ProductCategoryServiceImpl(ProductCategoryRepository categoryRepository,
                                      ProductCategoryMapper categoryMapper) {
        this.categoryRepository = categoryRepository;
        this.categoryMapper = categoryMapper;
    }

    /**
     * Retrieves all categories, optionally filtered by parent category.
     */
    @Override
    @Transactional(readOnly = true)
    public List<ProductCategoryDto> getAllCategories(Long parentId) {
        log.debug("Fetching categories with optional parentId: {}", parentId);
        List<ProductCategory> categories;
        if (parentId == null) {
            categories = categoryRepository.findAll();
        } else {
            categories = categoryRepository.findByParentCategoryId(parentId);
        }
        return categories.stream()
                .map(categoryMapper::toDto)
                .collect(Collectors.toList());
    }

    /**
     * Retrieves a category by its unique identifier.
     */
    @Override
    @Transactional(readOnly = true)
    public ProductCategoryDto getCategoryById(Long id) {
        log.debug("Fetching category with id: {}", id);
        ProductCategory category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + id));
        return categoryMapper.toDto(category);
    }

    /**
     * Creates a new product category.
     */
    @Override
    public ProductCategoryDto createCategory(ProductCategoryCreateRequest request) {
        log.info("Creating new category: {}", request.getName());
        validateCategoryCreateRequest(request);

        ProductCategory category = new ProductCategory();
        category.setName(request.getName());
        category.setDescription(request.getDescription());
        category.setDisplayOrder(request.getDisplayOrder());
        if (request.getParentId() != null) {
            ProductCategory parent = categoryRepository.findById(request.getParentId())
                    .orElseThrow(() -> new ResourceNotFoundException("Parent category not found with id: " + request.getParentId()));
            category.setParentCategory(parent);
        }

        ProductCategory saved = categoryRepository.save(category);
        log.info("Category created with id: {}", saved.getId());
        return categoryMapper.toDto(saved);
    }

    /**
     * Updates an existing product category.
     */
    @Override
    public ProductCategoryDto updateCategory(Long id, ProductCategoryUpdateRequest request) {
        log.info("Updating category with id: {}", id);
        ProductCategory existing = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + id));

        existing.setName(request.getName());
        existing.setDescription(request.getDescription());
        existing.setDisplayOrder(request.getDisplayOrder());
        if (request.getParentId() != null) {
            if (request.getParentId().equals(id)) {
                throw new IllegalArgumentException("A category cannot be its own parent");
            }
            ProductCategory parent = categoryRepository.findById(request.getParentId())
                    .orElseThrow(() -> new ResourceNotFoundException("Parent category not found with id: " + request.getParentId()));
            existing.setParentCategory(parent);
        } else {
            existing.setParentCategory(null);
        }

        ProductCategory updated = categoryRepository.save(existing);
        log.info("Category updated with id: {}", updated.getId());
        return categoryMapper.toDto(updated);
    }

    /**
     * Deletes a category by ID. Checks if category has children before deletion.
     */
    @Override
    public void deleteCategory(Long id) {
        log.info("Deleting category with id: {}", id);
        ProductCategory category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + id));

        List<ProductCategory> children = categoryRepository.findByParentCategoryId(id);
        if (!children.isEmpty()) {
            throw new IllegalStateException("Cannot delete category with id " + id + " because it has child categories");
        }

        categoryRepository.delete(category);
        log.info("Category deleted successfully: {}", id);
    }

    private void validateCategoryCreateRequest(ProductCategoryCreateRequest request) {
        if (request.getName() == null || request.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Category name must not be empty");
        }
        if (request.getDisplayOrder() < 0) {
            throw new IllegalArgumentException("Display order must be non-negative");
        }
    }
}