package com.qsp.serviceimpl;

import java.util.NoSuchElementException;
import java.util.Optional;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import com.qsp.controllers.ProductController;
import com.qsp.dto.AddProductDto;
import com.qsp.entity.Product;
import com.qsp.mapping.ModelMapper;
import com.qsp.repository.ProductRepository;
import com.qsp.service.ProductService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

	private final ProductRepository productRepo;
	private final ModelMapper modelMapper;

	@Override
	@Transactional
	public String addNewProductService(AddProductDto dto) {
		Product product = modelMapper.getProductFromAddProductDtoMapper(dto);
		product = productRepo.save(product);
		String response = "product saved inside inventory with product id: " + product.getPid();
		return response;
	}

	@Override
	@Cacheable(value = "product", key = "#id")
	public Product getProductByIdService(long id) {
		Optional<Product> optProduct = productRepo.findById(id);
		if (optProduct.isEmpty()) {
			throw new NoSuchElementException("No Product Found with this id " + id);
		}
		Product product = optProduct.get();
		if (!product.getIsActive()) {
			throw new NoSuchElementException("No Product Found with this id " + id);
		}
		return product;
	}

	@Override
	public Product deleteProductByIdService(long id) {

		Product product = getProductByIdService(id);
		product.setIsActive(false);
		product = productRepo.save(product);
		return product;
	}
}