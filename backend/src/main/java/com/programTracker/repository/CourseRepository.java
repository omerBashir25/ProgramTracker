package com.programTracker.repository;

import com.programTracker.model.Course;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRepository extends JpaRepository<Course, String> {
   List<Course> findByCourseIdStartingWith(String department);
}
