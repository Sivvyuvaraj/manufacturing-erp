package com.erp.manufacturing.masterdata;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class ProductService {
private final ProductRepository productRepository;

public ProductService(ProductRepository productRepository) {
	this.productRepository = productRepository;
}

public Product createProduct(Product product) {
	return productRepository.save(product);
}

public List<Product> getAllProducts(){
	return productRepository.findAll();
}

}