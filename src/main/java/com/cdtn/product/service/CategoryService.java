//package com.cdtn.product.service;
//
//import com.cdtn.product.dto.category.mapper.CategoryMapper;
//import com.cdtn.product.dto.category.request.CategoryRequest;
//import com.cdtn.product.entity.Category;
//import com.cdtn.product.entity.Product;
//import com.cdtn.product.exception.StoreException;
//import com.cdtn.product.repository.category.CategoryRepository;
//import com.cdtn.product.repository.product.ProductRepository;
//import jakarta.transaction.Transactional;
//import lombok.RequiredArgsConstructor;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//
//@Service
//@RequiredArgsConstructor
//public class CategoryService {
//
//    private final CategoryRepository categoryRepository;
//
//    private final ProductRepository productRepository;
//
//    private final CategoryMapper categoryMapper;
//
//    @Transactional
//    public Category createCategory(CategoryRequest categoryRequest) {
//        Category category = categoryMapper.createCategory(categoryRequest);
//        return categoryRepository.save(category);
//    }
//
//    @Transactional
//    public Category updateCategory(CategoryRequest categoryRequest, Long id) {
//        Category category = categoryRepository.findById(id).orElseThrow(() -> new StoreException("Không tìn thấy category nào phù hợp"));
//        categoryMapper.updateCategory(category, categoryRequest);
//        categoryRepository.save(category);
//        return category;
//    }
//
//    @Transactional
//    public void deleteCategory(Long id) {
//        List<Product> productList = productRepository.findAllByCategoryId(id);
//        productRepository.deleteAll(productList);
//
//        Category category = categoryRepository.findById(id).orElseThrow(() -> new StoreException("Không tìm thấy category"));
//        categoryRepository.delete(category);
//    }
//
//    public List<Category> getAll() {
//        return categoryRepository.findAll();
//    }
//
//}
