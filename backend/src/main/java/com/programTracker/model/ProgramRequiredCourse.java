package com.programTracker.model;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.Objects;

@Entity
@Table(name = "program_required_courses")
public class ProgramRequiredCourse {
    
    @EmbeddedId
    private ProgramRequiredCourseId id;
    
    // Getters and Setters
    public ProgramRequiredCourseId getId() {
        return id;
    }
    
    public void setId(ProgramRequiredCourseId id) {
        this.id = id;
    }
    
    // Composite Key Class
    @Embeddable
    public static class ProgramRequiredCourseId implements Serializable {
        
        @Column(name = "program_id")
        private String programId;
        
        @Column(name = "course_id")
        private String courseId;
        
        // Constructors
        public ProgramRequiredCourseId() {
        }
        
        public ProgramRequiredCourseId(String programId, String courseId) {
            this.programId = programId;
            this.courseId = courseId;
        }
        
        // Getters and Setters
        public String getProgramId() {
            return programId;
        }
        
        public void setProgramId(String programId) {
            this.programId = programId;
        }
        
        public String getCourseId() {
            return courseId;
        }
        
        public void setCourseId(String courseId) {
            this.courseId = courseId;
        }
        
        // equals and hashCode
        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            ProgramRequiredCourseId that = (ProgramRequiredCourseId) o;
            return Objects.equals(programId, that.programId) && 
                   Objects.equals(courseId, that.courseId);
        }
        
        @Override
        public int hashCode() {
            return Objects.hash(programId, courseId);
        }
    }
}