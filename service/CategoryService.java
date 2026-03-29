package com.shopping.website.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.shopping.website.exception.DuplicateCategoryException;
import com.shopping.website.exception.InvalidIDException;
import com.shopping.website.model.Category;
import com.shopping.website.repository.CategoryRepository;

@Service
public class CategoryService 
{
	@Autowired
	private CategoryRepository categoryRepository;

	public Category addCategory(Category category) {
		// TODO Auto-generated method stub4
		category.setCreated_at(java.time.LocalDateTime.now());
		if(category.getCategory_name() == null || category.getCategory_name().isEmpty()) 
		{
			throw new RuntimeException("Category name cannot be null or empty.");
		}else 
		{
			Category existingCategory = getCategoryByName(category.getCategory_name());
			if(existingCategory != null) 
			{
				throw new DuplicateCategoryException("Category with name: " + category.getCategory_name() + " already exists.");
			}
		}
		return categoryRepository.save(category);
	}

	public List<Category> getAllCategories() {
		// TODO Auto-generated method stub
		return categoryRepository.findAll();
	}

	public Category getCategoryById(int id) {

	    return categoryRepository.findById(id)
	            .orElseThrow(() -> new InvalidIDException("Category not found with id: " + id));
	}
	
	public Category getCategoryByName(String name) {
		// TODO Auto-generated method stub
		List<Category> categories = categoryRepository.findAll();
		for(Category category : categories) 
		{
			if(category.getCategory_name().equalsIgnoreCase(name)) 
			{
				return category;
			}
		}
		return null;
	}

	
}
