package com.shopping.website.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.shopping.website.model.Category;
import com.shopping.website.service.CategoryService;

@RestController
@RequestMapping("/api/categories")
public class CategoryController 
{

	@Autowired
	private CategoryService categoryService;
	@PostMapping("/add")
	public Category addCategory(@RequestBody Category category) 
	{
		return categoryService.addCategory(category);
	}
	
	@GetMapping("/all")
	public List<Category> getAllCategories() 
	{
		return categoryService.getAllCategories();
	}
	
	@GetMapping("/getbyid/{id}")
	public Category getCategoryById(@PathVariable int id) 
	{
		return categoryService.getCategoryById(id);
	}
	
	@GetMapping("/getbyname/{name}")
	public Category getCategoryByName(@PathVariable String name) 
	{
		return categoryService.getCategoryByName(name);
	}
}
