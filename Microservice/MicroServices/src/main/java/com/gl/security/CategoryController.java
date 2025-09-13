package com.gl.security;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;



@RestController
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    @PostMapping("/category/add")
    public ResponseEntity<String> add(@RequestParam String name) {
        Category category = new Category(name);
        categoryService.add(category);
        return ResponseEntity.status(HttpStatus.OK)
                             .body("Category Added Successfully");
    }

    @GetMapping("/category/getall")
    public ResponseEntity getAll() {
        List<Category> categories = categoryService.getAll();
        return ResponseEntity.status(HttpStatus.OK).body(categories);
    }

    @GetMapping("/category/getbyid")
    public ResponseEntity getById(@RequestParam int id) {
        try {
            Category category = categoryService.getById(id);
            if (category != null) {
                return ResponseEntity.status(HttpStatus.OK).body(category);
            }
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Category not found");
        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Category not found");
        }
    }

    @PutMapping("/category/update")
    public ResponseEntity update(@RequestParam int id, @RequestParam String name) {
        Category category = new Category(name);
        category.setId(id);
        categoryService.update(category);
        return ResponseEntity.status(HttpStatus.OK).body("Category updated successfully");
    }

    @DeleteMapping("/category/delete")
    public ResponseEntity delete(@RequestParam int id) {
        categoryService.delete(id);
        return ResponseEntity.status(HttpStatus.OK).body("Category deleted successfully");
    }
}