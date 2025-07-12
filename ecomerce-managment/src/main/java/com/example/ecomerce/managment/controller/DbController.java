package com.example.ecomerce.managment.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.ecomerce.managment.Model.ProductEntity;
import com.example.ecomerce.managment.service.DbService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;





@RestController
@RequestMapping("/crud")
public class DbController {
	
	@Autowired
	private DbService productDbService;
	
	@PostMapping("/product")
	public ProductEntity creaProductEntity(@RequestBody ProductEntity p) {
		
		return productDbService.createDbProduct(p);
	}
	
	
	@GetMapping("/allProduct")
	public List<ProductEntity> getallMovies() {
		return productDbService.getallMovies();
	}
	
	@GetMapping("/product/{id}")
	public ProductEntity getByProductId(@PathVariable Long id) {
		if(productDbService.getByProductId(id).isPresent()) {
			return productDbService.getByProductId(id).get();
		}
		return null;
	}
	
	@PutMapping("updateProduct/{id}")
	public ProductEntity updateProduct(@PathVariable Long id, @RequestBody ProductEntity p) {
		return productDbService.updateProduct(id,p);
	}
	
	@DeleteMapping("/deleteProduct/{id}")
	public String deleteProduct(@PathVariable Long id) {
		return productDbService.deleteProduct(id);
	}
	
	
	
	

}
