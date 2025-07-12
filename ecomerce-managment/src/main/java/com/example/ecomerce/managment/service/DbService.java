package com.example.ecomerce.managment.service;

import java.util.List;
import java.util.Optional;

import com.example.ecomerce.managment.Model.ProductEntity;

public interface DbService {
	public ProductEntity createDbProduct(ProductEntity p);

	public List<ProductEntity> getallMovies();

	Optional<ProductEntity> getByProductId(Long id);

	public ProductEntity updateProduct(Long id, ProductEntity p);

	public String deleteProduct(Long id);
}
