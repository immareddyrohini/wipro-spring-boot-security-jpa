package com.gl.security;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;



@Service
public class CourseService {
    @Autowired
    CourseRepo repo;

    public void add(Course course) {
        repo.save(course);
    }

    public List<Course> getAll() {
        return repo.findAll();
    }

    public Course getById(int id) {
        Optional<Course> courseOpt = repo.findById(id);
        if (courseOpt.isPresent()) {
            return courseOpt.get();
        }
        return null;
    }

    public void update(Course course) {
        repo.save(course);
    }

    public void delete(int id) {
        Course course = new Course();
        course.setId(id);
        repo.delete(course);
    }
}
