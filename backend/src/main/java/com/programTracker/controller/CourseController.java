package com.programTracker.controller;

import com.programTracker.model.Course;
import com.programTracker.repository.CourseRepository;

import java.util.List;

import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/courses")
public class CourseController {
    
    private final CourseRepository courseRepository;

    public CourseController(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    @GetMapping
    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    @GetMapping("/{id}")
    public Course getCourseById(@PathVariable String id) {
        return courseRepository.findById(id).orElse(null);
    }
    @GetMapping("/department/{dept}")
    public List<Course> getCoursesByDepartment(@PathVariable String dept) {
        return courseRepository.findByCourseIdStartingWith(dept.toUpperCase());
    }
}
