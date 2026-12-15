package com.xxxx.productservice.service;

import com.xxxx.productservice.dto.Request.CreateProductReq;
import com.xxxx.productservice.dto.Request.ProductFilter;
import com.xxxx.productservice.entity.Product;

import java.util.List;

public interface ProductService {
    Product create(CreateProductReq createProductReq);
    List<Product> search(ProductFilter productFilter);
}
