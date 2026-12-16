package com.xxxx.productservice.service.impl;

import com.xxxx.productservice.dto.Request.CreateProductReq;
import com.xxxx.productservice.dto.Request.DeductStockItem;
import com.xxxx.productservice.dto.Request.DeductStockReq;
import com.xxxx.productservice.dto.Request.ProductFilter;
import com.xxxx.productservice.entity.Product;
import com.xxxx.productservice.exception.ApplicationException;
import com.xxxx.productservice.mapper.ProductMapper;
import com.xxxx.productservice.repository.CategoryRepository;
import com.xxxx.productservice.repository.ProductRepository;
import com.xxxx.productservice.service.ProductService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Comparator;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final ProductMapper productMapper;

    @Override
    public Product create(CreateProductReq createProductReq) {
        var existedCategoryOptional = categoryRepository.findById(createProductReq.getCategoryId());
        if(existedCategoryOptional.isEmpty()) {
            throw new ApplicationException("Category not found");
        }

        Product creatingProduct = productMapper.toEntity(createProductReq);
        return productRepository.save(creatingProduct);
    }

    @Override
    public List<Product> search(ProductFilter productFilter) {
        return productRepository.findByIdInAndIsDeletedFalse(productFilter.getIds());
    }

    @Override
    @Transactional
    public void deductStock(DeductStockReq items) {
        items.getItems().stream()
                .sorted(Comparator.comparing(DeductStockItem::getProductId))
                .forEach(item -> {
                    int updated = productRepository.deductStock(item.getProductId(), item.getQuantity());
                    if (updated == 0) {
                        Product p = productRepository.findById(item.getProductId())
                                .filter(prod -> !Boolean.TRUE.equals(prod.getIsDeleted()))
                                .orElseThrow(() -> new ApplicationException("Product " + item.getProductId() + " không tồn tại"));
                        throw new ApplicationException("Product " + item.getProductId() + " không đủ tồn kho (còn " + p.getStock() + ")");
                    }
                });
    }
}
