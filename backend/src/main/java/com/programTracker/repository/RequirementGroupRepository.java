package com.programTracker.repository;

import com.programTracker.model.Course;
import com.programTracker.model.RequirementGroup;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RequirementGroupRepository extends JpaRepository<RequirementGroup, Integer> {
    
    // Find all requirement groups for a program
    List<RequirementGroup> findByProgramId(String programId);
    
    // Get all courses in a requirement group - USE NATIVE SQL
    @Query(value = "SELECT c.* FROM courses c " +
                   "INNER JOIN requirement_group_courses rgc ON c.course_id = rgc.course_id " +
                   "WHERE rgc.group_id = :groupId",
           nativeQuery = true)
    List<Course> findCoursesByGroupId(@Param("groupId") Integer groupId);
}