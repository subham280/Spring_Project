package com.qsp.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.qsp.dto.AddProductDto;
import com.qsp.dto.ApiResponse;
import com.qsp.dto.ProductResponseDto;
import com.qsp.entity.Product;
import com.qsp.mapping.ModelMapper;
import com.qsp.service.ProductService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1.0/product")
@RequiredArgsConstructor
public class ProductController {
	private final ProductService productService;
	
	private final ModelMapper modelMapper;

	@PostMapping
	public ResponseEntity<ApiResponse> addNewProductController(@Valid @RequestBody AddProductDto dto) {
		String serviceResponse = productService.addNewProductService(dto);
		ApiResponse apiResponse = ApiResponse.builder()
				.serviceName("PRODUCT_SERVICE")
				.status(true).type("string")
				.payload(serviceResponse).build();
		return new ResponseEntity<ApiResponse>(apiResponse, HttpStatus.CREATED);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ApiResponse> getProductByIdController(long id){
		Product product=productService.getProductByIdService(id);
		ProductResponseDto dto=modelMapper.entityToProductResponseDtoMapper(product);
		ApiResponse apiResponse=ApiResponse.builder()
				.serviceName("PRODUCT_SERVICE")
				.status(true)
				.type("object")
				.payload(dto)
				.build();
		return new ResponseEntity<ApiResponse>(apiResponse,HttpStatus.OK);
		
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<ApiResponse> deleteProductByIdController(long id){
		productService.deleteProductByIdService(id);
		ApiResponse apiResponse=ApiResponse.builder()
				.serviceName("PRODUCT_SERVICE")
				.status(true)
				.type("string")
				.payload("Product Delete")
				.build();
		return new ResponseEntity<ApiResponse>(apiResponse,HttpStatus.OK);
	}
}