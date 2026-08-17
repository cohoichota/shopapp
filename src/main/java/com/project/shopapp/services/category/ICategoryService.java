package com.project.shopapp.services.category;

import java.util.List;

import com.project.shopapp.dtos.CategoryDTO;
import com.project.shopapp.models.Category;

public interface ICategoryService {
  Category createCategory(CategoryDTO categoryDTO);

  List<Category> getAllCategories();

  Category getCategoryById(long id);

  Category updateCategory(long id, CategoryDTO categoryDTO);

  Category deleteCategory(long id) throws Exception;
}
