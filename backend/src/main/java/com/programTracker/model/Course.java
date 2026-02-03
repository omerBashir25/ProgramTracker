package com.programTracker.model;

import jakarta.persistence.*;

@Entity
@Table(name = "courses")
public class Course {
  
    @Id
    @Column(name = "course_id")
    private String courseId;
    
    @Column(name = "course_name")
    private String courseName;
    
    @Column(name = "credits")
    private Integer credits;
    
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
