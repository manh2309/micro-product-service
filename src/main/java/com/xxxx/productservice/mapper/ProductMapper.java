package com.xxxx.productservice.mapper;

import com.xxxx.productservice.dto.Request.CreateProductReq;
import com.xxxx.productservice.entity.Product;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    Product toEntity(CreateProductReq createProductReq);
}
