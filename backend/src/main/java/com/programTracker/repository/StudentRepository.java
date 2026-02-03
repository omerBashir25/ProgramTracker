package com.programTracker.repository;


import com.programTracker.model.Student;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {
    
    // That's it! Spring Boot creates all the methods automatically:
    // - findAll() - get all students
    // - findById(id) - get student by ID
    // - save(student) - save/update student
    // - delete(student) - delete student

    List<Student> findByStudentNameContainingIgnoreCase(String name);
}
