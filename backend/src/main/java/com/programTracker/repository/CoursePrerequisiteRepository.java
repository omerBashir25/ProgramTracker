package com.programTracker.repository;

import com.programTracker.model.CoursePrerequisite;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CoursePrerequisiteRepository extends JpaRepository<CoursePrerequisite, CoursePrerequisite.CoursePrerequisiteId> {
    
    // Get all prerequisites for a specific course
    @Query(value = "SELECT prerequisite_id FROM course_prerequisites WHERE course_id = :courseId",
           nativeQuery = true)
    List<String> findPrerequisitesByCourseId(@Param("courseId") String courseId);
}