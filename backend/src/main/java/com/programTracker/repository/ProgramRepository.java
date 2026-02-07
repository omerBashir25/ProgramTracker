package com.programTracker.repository;

import com.programTracker.model.Course;
import com.programTracker.model.Program;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ProgramRepository extends JpaRepository<Program, String>{
@Query("SELECT c FROM Course c WHERE c.courseId IN " +
           "(SELECT prc.id.courseId FROM ProgramRequiredCourse prc WHERE prc.id.programId = :programId)")
    List<Course> findRequiredCourses(@Param("programId") String programId);
    
}
    

