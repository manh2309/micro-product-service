package com.xxxx.productservice.controller;

import com.xxxx.productservice.dto.BaseResponse;
import com.xxxx.productservice.dto.Request.CreateProductReq;
import com.xxxx.productservice.dto.Request.DeductStockItem;
import com.xxxx.productservice.dto.Request.DeductStockReq;
import com.xxxx.productservice.dto.Request.ProductFilter;
import com.xxxx.productservice.entity.Product;
import com.xxxx.productservice.service.ProductService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/v1/products")
public class ProductController {
    private final ProductService productService;

    @PostMapping
    public ResponseEntity<BaseResponse<Product>> create(@RequestBody @Valid CreateProductReq createProductReq) {
        return ResponseEntity.ok(new BaseResponse<>(productService.create(createProductReq), "success"));
    }

    @PostMapping("/search")
    public ResponseEntity<BaseResponse<List<Product>>> search(@RequestBody @Valid ProductFilter productFilter) {
        List<Product> products = productService.search(productFilter);
        return ResponseEntity.ok(new BaseResponse<>(products, "success"));
    }

    @PostMapping("/deduct-stock")
    public ResponseEntity<?> deductStock(@RequestBody @Valid DeductStockReq items) {
        productService.deductStock(items);
        return ResponseEntity.ok(new BaseResponse<>(null, "success"));
    }
}
