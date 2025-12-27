package com.vibo.product_cart_service.mapper;

import com.vibo.product_cart_service.dto.ProductDto;
import com.vibo.product_cart_service.entity.Product;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductMapper {
//    @Mapping(target = "id", ignore = true)
    Product toEntity(ProductDto dto);
}
