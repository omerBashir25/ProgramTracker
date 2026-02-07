package com.programTracker.service;

import com.programTracker.dto.StudentProgressDTO;
import com.programTracker.dto.StudentProgressDTO.CategoryProgress;
import com.programTracker.dto.StudentProgressDTO.CourseInfo;
import com.programTracker.model.Course;
import com.programTracker.model.RequirementGroup;
import com.programTracker.model.Student;
import com.programTracker.repository.RequirementGroupRepository;
import com.programTracker.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class StudentService {
    
    private final StudentRepository studentRepository;
    private final RequirementGroupRepository requirementGroupRepository;
    
    // Constructor injection - only 2 repositories needed now!
    public StudentService(
            StudentRepository studentRepository,
            RequirementGroupRepository requirementGroupRepository) {
        this.studentRepository = studentRepository;
        this.requirementGroupRepository = requirementGroupRepository;
    }
    
    /**
     * Calculate complete progress report for a student
     * Shows progress in ALL requirement groups (core + electives)
     */
    public StudentProgressDTO calculateProgress(Integer studentId) {
        // 1. Get student with completed courses
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));
        
        // 2. Extract completed course IDs for quick lookup
        Set<String> completedCourseIds = student.getCompletedCourses().stream()
                .map(Course::getCourseId)
                .collect(Collectors.toSet());
        
        // 3. Create progress DTO with basic student info
        StudentProgressDTO progress = new StudentProgressDTO();
        progress.setStudentId(student.getStudentId());
        progress.setStudentName(student.getStudentName());
        progress.setProgramId(student.getProgramId());
        progress.setTotalCredits(student.getTotalCredits());
        
        // 4. Get ALL requirement groups for this program
        // This includes: CS Core, Math Core, Co-op, CS Electives, Science Electives
        List<RequirementGroup> groups = requirementGroupRepository
                .findByProgramId(student.getProgramId());
        
       // 5. Build progress for each group
List<CategoryProgress> categories = new ArrayList<>();
for (RequirementGroup group : groups) {
    System.out.println("\n=== Group: " + group.getGroupName() + " ===");
    System.out.println("Group ID: " + group.getGroupId());
    
    // Get all courses in this group
    List<Course> coursesInGroup = requirementGroupRepository
            .findCoursesByGroupId(group.getGroupId());
    
    System.out.println("Courses returned: " + coursesInGroup.size());
    
    if (coursesInGroup.isEmpty()) {
        System.out.println("WARNING: No courses found for this group!");
    } else {
        System.out.println("First few courses:");
        for (int i = 0; i < Math.min(3, coursesInGroup.size()); i++) {
            Course c = coursesInGroup.get(i);
            System.out.println("  - " + c.getCourseId() + ": " + c.getCourseName());
        }
    }
    
    // Build category progress
    CategoryProgress category = buildCategory(
            group.getGroupName(),
            coursesInGroup,
            group.getRequiredCount(),
            completedCourseIds
    );
    
    categories.add(category);
}
        
        progress.setCategories(categories);
        return progress;
    }
    
    /**
     * Build progress for a single category (works for both core and electives!)
     * 
     * @param categoryName Name to display (e.g., "CS Core Courses")
     * @param allCourses All courses in this category
     * @param requiredCount How many courses required (for core = all, for electives = subset)
     * @param completedCourseIds Set of course IDs the student has completed
     * @return CategoryProgress with completed/remaining lists
     */
    private CategoryProgress buildCategory(
            String categoryName,
            List<Course> allCourses,
            int requiredCount,
            Set<String> completedCourseIds) {
        
        // Split courses into completed and remaining
        List<CourseInfo> completedCourses = new ArrayList<>();
        List<CourseInfo> remainingCourses = new ArrayList<>();
        
        for (Course course : allCourses) {
            // Create simple course info object
            CourseInfo courseInfo = new CourseInfo(
                    course.getCourseId(),
                    course.getCourseName(),
                    course.getCredits()
            );
            
            // Check if student completed this course
            if (completedCourseIds.contains(course.getCourseId())) {
                completedCourses.add(courseInfo);
            } else {
                remainingCourses.add(courseInfo);
            }
        }
        
        // Build and return category
        CategoryProgress category = new CategoryProgress();
        category.setCategoryName(categoryName);
        category.setCompleted(completedCourses.size());
        category.setTotal(requiredCount);
        category.setCompletedCourses(completedCourses);
        category.setRemainingCourses(remainingCourses);
        
        return category;
    }
}