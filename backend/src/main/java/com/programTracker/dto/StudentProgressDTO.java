package com.programTracker.dto;

import java.util.List;

public class StudentProgressDTO {
    
    private Integer studentId;
    private String studentName;
    private String programId;
    private Integer totalCredits;
    private List<CategoryProgress> categories;
    
    // Constructor
    public StudentProgressDTO() {
    }
    
    // Getters and Setters
    public Integer getStudentId() {
        return studentId;
    }
    
    public void setStudentId(Integer studentId) {
        this.studentId = studentId;
    }
    
    public String getStudentName() {
        return studentName;
    }
    
    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }
    
    public String getProgramId() {
        return programId;
    }
    
    public void setProgramId(String programId) {
        this.programId = programId;
    }
    
    public Integer getTotalCredits() {
        return totalCredits;
    }
    
    public void setTotalCredits(Integer totalCredits) {
        this.totalCredits = totalCredits;
    }
    
    public List<CategoryProgress> getCategories() {
        return categories;
    }
    
    public void setCategories(List<CategoryProgress> categories) {
        this.categories = categories;
    }
    
    // Inner class for category progress
    public static class CategoryProgress {
        private String categoryName;
        private Integer completed;
        private Integer total;
        private List<CourseInfo> completedCourses;
        private List<CourseInfo> remainingCourses;
        
        // Constructor
        public CategoryProgress() {
        }
        
        // Getters and Setters
        public String getCategoryName() {
            return categoryName;
        }
        
        public void setCategoryName(String categoryName) {
            this.categoryName = categoryName;
        }
        
        public Integer getCompleted() {
            return completed;
        }
        
        public void setCompleted(Integer completed) {
            this.completed = completed;
        }
        
        public Integer getTotal() {
            return total;
        }
        
        public void setTotal(Integer total) {
            this.total = total;
        }
        
        public List<CourseInfo> getCompletedCourses() {
            return completedCourses;
        }
        
        public void setCompletedCourses(List<CourseInfo> completedCourses) {
            this.completedCourses = completedCourses;
        }
        
        public List<CourseInfo> getRemainingCourses() {
            return remainingCourses;
        }
        
        public void setRemainingCourses(List<CourseInfo> remainingCourses) {
            this.remainingCourses = remainingCourses;
        }
    }
    
    // Inner class for course info
    public static class CourseInfo {
        private String courseId;
        private String courseName;
        private Integer credits;
        
        // Constructor
        public CourseInfo() {
        }
        
        public CourseInfo(String courseId, String courseName, Integer credits) {
            this.courseId = courseId;
            this.courseName = courseName;
            this.credits = credits;
        }
        
        // Getters and Setters
        public String getCourseId() {
            return courseId;
        }
        
        public void setCourseId(String courseId) {
            this.courseId = courseId;
        }
        
        public String getCourseName() {
            return courseName;
        }
        
        public void setCourseName(String courseName) {
            this.courseName = courseName;
        }
        
        public Integer getCredits() {
            return credits;
        }
        
        public void setCredits(Integer credits) {
            this.credits = credits;
        }
    }
}
