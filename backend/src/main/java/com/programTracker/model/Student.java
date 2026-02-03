package com.programTracker.model;

import java.util.Set;


import jakarta.persistence.*;

@Entity
@Table(name = "students")
public class Student {
    
    @Id
    @Column(name = "student_id")
    private Integer studentId;
    
    @Column(name = "student_name")
    private String studentName;
    
    @Column(name = "program_id")
    private String programId;
    
    @Column(name = "total_credits")
    private Integer totalCredits;

    @ManyToMany
    @JoinTable(
        name = "student_completed_courses",
        joinColumns = @JoinColumn(name = "student_id"),
        inverseJoinColumns = @JoinColumn(name = "course_id")
    )
    private Set<Course> completedCourses;
    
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

    public Set<Course> getCompletedCourses() {
        return completedCourses;
    }
    public void setCompletedCourses(Set<Course> completedCourses) {
        this.completedCourses = completedCourses;
    }
}
