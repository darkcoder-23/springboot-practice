package com.example.ecomerce.managment.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.ecomerce.managment.dto.ProductDto;
import com.example.ecomerce.managment.service.ProductService;
import org.springframework.web.bind.annotation.PutMapping;



@RestController
@RequestMapping("api/v1")
public class ProductController {
	
	@Autowired 
	private ProductService getDatails;
	
	@GetMapping("/getList")
	public List<ProductDto> getProductDetails() {
		return getDatails.getProductDetials();
	}
	
	@PostMapping("/createList")
	public boolean createProductList(@RequestBody ProductDto newList) {
		return getDatails.createProduct(newList);
	}
	
	@GetMapping("/byId/{myId}")
	public  List<ProductDto> productDetialsById(@PathVariable int myId) {
		
		return getDatails.getProductById(myId);
	}
	
	@DeleteMapping("/removeByid/{myId}")
	public ProductDto removeProductByid(@PathVariable int myId) {
		return getDatails.deteteProductById(myId);
	}
	
	
	@PutMapping("id/{id}")
	public ProductDto createProductById(@PathVariable int id, @RequestBody ProductDto myProduct) {
		return getDatails.createProductById(id, myProduct);
	}
	
	

}
