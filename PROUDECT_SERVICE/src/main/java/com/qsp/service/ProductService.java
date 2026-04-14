package com.qsp.service;

import com.qsp.dto.AddProductDto;
import com.qsp.entity.Product;

public interface ProductService {
	
	public String addNewProductService(AddProductDto dto);
	
	public Product getProductByIdService(long id);
	
	public Product deleteProductByIdService(long id); 

}