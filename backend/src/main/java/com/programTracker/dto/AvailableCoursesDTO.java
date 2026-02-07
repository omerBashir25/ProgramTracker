package com.programTracker.dto;

import java.util.List;

public class AvailableCoursesDTO {
    
    private Integer studentId;
    private String studentName;
    private List<CourseWithReason> availableCourses;
    private List<CourseWithReason> blockedCourses;
    
    // Constructor
    public AvailableCoursesDTO() {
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
    
    public List<CourseWithReason> getAvailableCourses() {
        return availableCourses;
    }
    
    public void setAvailableCourses(List<CourseWithReason> availableCourses) {
        this.availableCourses = availableCourses;
    }
    
    public List<CourseWithReason> getBlockedCourses() {
        return blockedCourses;
    }
    
    public void setBlockedCourses(List<CourseWithReason> blockedCourses) {
        this.blockedCourses = blockedCourses;
    }
    
    // Inner class for course with reason
    public static class CourseWithReason {
        private String courseId;
        private String courseName;
        private Integer credits;
        private String reason;
        
        public CourseWithReason() {
        }
        
        public CourseWithReason(String courseId, String courseName, Integer credits, String reason) {
            this.courseId = courseId;
            this.courseName = courseName;
            this.credits = credits;
            this.reason = reason;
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
        
        public String getReason() {
            return reason;
        }
        
        public void setReason(String reason) {
            this.reason = reason;
        }
    }
}
