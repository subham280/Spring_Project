package com.qsp.dto;
import java.math.BigDecimal;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AddProductDto {
	
	@NotBlank(message = "Product name can't be null or empty")
	@Size(min = 3,max = 20,message = "Name length should be between 3 to 20")
	private String name;
	
	@NotBlank(message = "Product description can't be null or empty")
	@Size(min = 3,max = 100,message = "description length should be between 10 to 100")
	private String description;
	
	@NotBlank(message = "Product brand can't be null or empty")
	private String brand;
	
	@NotBlank(message = "Product category can't be null or empty")
	private String category;
	
	@PositiveOrZero(message = "Product stock can't be null or minus")
	private Integer stock;
	
	@PositiveOrZero(message = "Product stock can't be null or minus")
	private BigDecimal price;
}