package com.qsp.mapping;

import java.time.LocalDateTime;
import org.springframework.stereotype.Component;
import com.qsp.dto.AddProductDto;
import com.qsp.dto.ProductResponseDto;
import com.qsp.entity.Product;

@Component
public class ModelMapper {
	public Product getProductFromAddProductDtoMapper(AddProductDto dto) {
		Product product = Product.builder().name(dto.getName()).desciprtion(dto.getDescription()).brand(dto.getBrand())
				.category(dto.getCategory()).stock(dto.getStock()).price(dto.getPrice()).isActive(true)
				.createdAt(LocalDateTime.now()).updatedAt(LocalDateTime.now()).build();
		return product;
	}

	public ProductResponseDto entityToProductResponseDtoMapper(Product product) {
		return ProductResponseDto.builder().name(product.getName()).brand(product.getBrand())
				.description(product.getDesciprtion()).catagory(product.getCategory()).price(product.getPrice())
				.build();

	}
}