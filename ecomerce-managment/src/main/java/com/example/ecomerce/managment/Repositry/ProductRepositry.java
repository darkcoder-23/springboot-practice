package com.example.ecomerce.managment.Repositry;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.ecomerce.managment.Model.ProductEntity;

@Repository
public interface ProductRepositry extends JpaRepository<ProductEntity, Long>{
	

}
