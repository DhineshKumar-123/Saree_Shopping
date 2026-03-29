package com.shopping.website.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shopping.website.model.Category;

public interface CategoryRepository extends JpaRepository<Category, Integer> {

}
