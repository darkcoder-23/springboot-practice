package com.example.ecomerce.managment.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ecomerce.managment.Model.ProductEntity;
import com.example.ecomerce.managment.Repositry.ProductRepositry;
import com.example.ecomerce.managment.service.DbService;

@Service
public class DbServiceImpl implements DbService {
	@Autowired
	private ProductRepositry productRepo;
	
	// CREATE CRUD Function;
	public ProductEntity createDbProduct(ProductEntity p) {
		
		return productRepo.save(p);
	}

	public List<ProductEntity> getallMovies() {
		
		return productRepo.findAll();
	}

	
	public Optional<ProductEntity> getByProductId(Long id) {
		return productRepo.findById(id);
	}

	public ProductEntity updateProduct(Long id, ProductEntity p) {
		
		Optional<ProductEntity> existingProduct = productRepo.findById(id);
		
		if(existingProduct.isPresent()) {
			ProductEntity updateProduct = existingProduct.get();
			updateProduct.setProduct_name(p.getProduct_name());
			updateProduct.setProduct_type(p.getProduct_type());
			return productRepo.save(updateProduct);
		}
		
		return null;
	}

	public String deleteProduct(Long id) {
		Optional<ProductEntity> existingProduct = productRepo.findById(id);
		
		if(existingProduct.isPresent()) {
			productRepo.deleteById(id);
			return "Product with the id - "+id+ " is deleted!";
		}
		
		return "Product with the given id doesn't exists";
	}
	
	
	

}
