package com.project.shopapp.services.category;

import java.util.List;

import org.springframework.data.crossstore.ChangeSetPersister;

import com.project.shopapp.dtos.CategoryDTO;
import com.project.shopapp.models.Category;
import com.project.shopapp.models.Product;
import com.project.shopapp.repositories.CategoryRepository;
import com.project.shopapp.repositories.ProductRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CategoryService implements ICategoryService {
  private final CategoryRepository categoryRepository;
  private final ProductRepository productRepository;

  @Override
  @Transactional
  public Category createCategory(CategoryDTO categoryDTO) {
    Category newCategory = Category
        .builder()
        .name(categoryDTO.getName())
        .build();
    return categoryRepository.save(newCategory);
  }

  @Override
  public List<Category> getAllCategories() {
    return categoryRepository.findAll();
  }

  @Override
  public Category getCategoryById(long id) {
    return categoryRepository.findById(id).orElseThrow(() -> new RuntimeException("Category not found"));
  }

  @Override
  @Transactional
  public Category updateCategory(long categoryId, CategoryDTO categoryDTO) {
    Category existingCategory = getCategoryById(categoryId);
    existingCategory.setName(categoryDTO.getName());
    categoryRepository.save(existingCategory);
    return existingCategory;
  }

  @Override
  @Transactional
  public Category deleteCategory(long id) throws Exception {
    Category category = categoryRepository.findById(id)
        .orElseThrow(() -> new ChangeSetPersister.NotFoundException());

    List<Product> products = productRepository.findByCategory(category);
    if (!products.isEmpty()) {
      throw new IllegalStateException("Cannot delete category with associated products");
    } else {
      categoryRepository.deleteById(id);
      return category;
    }
  }

}
