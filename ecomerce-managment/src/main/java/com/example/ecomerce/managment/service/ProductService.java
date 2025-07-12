package com.example.ecomerce.managment.service;

import java.util.List;

import com.example.ecomerce.managment.dto.ProductDto;

public interface ProductService {
	
	public List<ProductDto> getProductDetials();
	
	public boolean createProduct( ProductDto newList );
	
	public List<ProductDto> getProductById(int myId);
	
	public ProductDto deteteProductById(int myId);
	
	public ProductDto createProductById(int id, ProductDto myProduct);
	

}
