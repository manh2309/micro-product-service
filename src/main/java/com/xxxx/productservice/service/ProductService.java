package com.xxxx.productservice.service;

import com.xxxx.productservice.dto.Request.CreateProductReq;
import com.xxxx.productservice.entity.Product;

public interface ProductService {
    Product create(CreateProductReq createProductReq);
}
