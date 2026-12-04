package com.erp.manufacturing.masterdata.product;

import java.util.List;

import org.springframework.stereotype.Service;

import com.erp.manufacturing.exception.DuplicateResourceException;
import com.erp.manufacturing.exception.ResourceNotFoundException;

@Service
public class ProductService {
private final ProductRepository productRepository;

public ProductService(ProductRepository productRepository) {
	this.productRepository = productRepository;
}

public Product createProduct(Product product) {
	if(productRepository.existsByProductCode(product.getProductCode())) {
		throw new DuplicateResourceException("Product code already exists: "+product.getProductCode());
	}
	return productRepository.save(product);
}

public List<Product> getAllProducts(){
	return productRepository.findAll();
}
public Product getProductById(Long id) {
	return productRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Product not found with this ID "+id));
}
public Product updateProduct(Long id, Product updatedProduct) {
    Product existing = getProductById(id);
    existing.setName(updatedProduct.getName());
    existing.setDescription(updatedProduct.getDescription());
    existing.setUnit(updatedProduct.getUnit());
    return productRepository.save(existing);
}

public void deleteProduct(Long id) {
	Product existing=getProductById(id);
	productRepository.delete(existing);
}

}