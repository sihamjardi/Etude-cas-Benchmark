package com.benchmark.servicec.controllers;

import com.benchmark.servicec.entities.Category;
import com.benchmark.servicec.entities.Item;
import com.benchmark.servicec.services.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    @GetMapping
    public Page<Category> getAll(@RequestParam int page, @RequestParam int size) {
        return categoryService.getAllCategories(PageRequest.of(page, size));
    }

    @GetMapping("/{id}")
    public Category getById(@PathVariable Long id) {
        return categoryService.getCategoryById(id);
    }

    @PostMapping
    public Category create(@RequestBody Category category) {
        return categoryService.createCategory(category);
    }

    @PutMapping("/{id}")
    public Category update(@PathVariable Long id, @RequestBody Category category) {
        return categoryService.updateCategory(id, category);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        categoryService.deleteCategory(id);
    }

    @GetMapping("/{id}/items")
    public List<Item> getItems(@PathVariable Long id) {
        return categoryService.getCategoryById(id).getItems();
    }
}
