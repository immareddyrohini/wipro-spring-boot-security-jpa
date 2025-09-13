package com.gl.security;


import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;



@Service
public class CategoryService {
    @Autowired
    CategoryRepo repo;

    public void add(Category category) {
        repo.save(category);
    }

    public List<Category> getAll() {
        return repo.findAll();
    }

    public Category getById(int id) {
        Optional<Category> categoryOpt = repo.findById(id);
        if (categoryOpt.isPresent()) {
            return categoryOpt.get();
        }
        return null;
    }

    public void update(Category category) {
        repo.save(category);
    }

    public void delete(int id) {
        Category category = new Category();
        category.setId(id);
        repo.delete(category);
    }
}