package com.shopping.website.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.shopping.website.model.Category;
import com.shopping.website.model.Product;
import com.shopping.website.service.CategoryService;
import com.shopping.website.service.ProductService;


@RestController
@RequestMapping("/api/products")
public class ProductController 
{
	@Autowired
	private ProductService productService;
	
	@Autowired
	private CategoryService categoryService;
	
	@PostMapping("/addProduct/{cid}")
	public Product addProduct(@RequestBody Product product, @PathVariable int cid)
	{
		product.setCreatedAt(java.time.LocalDateTime.now());
		Category category1 = categoryService.getCategoryById(cid);
		if(category1 == null) 
		{
			throw new RuntimeException("Category not found with id: " + cid);
		}
		else 
		{
			if(!category1.isIs_active()) 
			{
				throw new RuntimeException("Category with id: " + cid + " is not active.");
			}
			product.setCategory(category1);
		}
		return productService.addProduct(product);
		
	}

}
