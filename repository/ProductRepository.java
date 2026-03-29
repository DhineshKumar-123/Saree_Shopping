package com.shopping.website.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shopping.website.model.Product;

public interface ProductRepository extends JpaRepository<Product, Integer>
{
	

}
