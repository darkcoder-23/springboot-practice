package com.example.ecomerce.managment.service.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.example.ecomerce.managment.dto.ProductDto;
import com.example.ecomerce.managment.service.ProductService;


@Service
public class ProductServiceImpl implements ProductService {
	
	private Map<Integer, ProductDto>  productEntry = new HashMap<>();
	
	public List<ProductDto> getProductDetials() {
		
		List<ProductDto> productList  = new ArrayList<>(productEntry.values());
		return productList;
	}
	
	public boolean createProduct(ProductDto newList) {
		
		productEntry.put(newList.getId(), newList);
	
		return true;
	}

	public List<ProductDto> getProductById(int myId)  {

		List<ProductDto> productById = new ArrayList<>();
		productById.add(productEntry.get(myId));
		return productById;		
	}
	
	public ProductDto deteteProductById(int myId) {
		return productEntry.remove(myId);
	}
	
	public ProductDto createProductById(int id, ProductDto myProduct) {
		return productEntry.put(id,myProduct);
	}
	

	
	
}
