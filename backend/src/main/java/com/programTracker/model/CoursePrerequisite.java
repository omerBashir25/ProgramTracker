package com.programTracker.model;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.Objects;

@Entity
@Table(name = "course_prerequisites")
public class CoursePrerequisite {
    
    @EmbeddedId
    private CoursePrerequisiteId id;
    
    public CoursePrerequisiteId getId() {
        return id;
    }
    
    public void setId(CoursePrerequisiteId id) {
        this.id = id;
    }
    
    @Embeddable
    public static class CoursePrerequisiteId implements Serializable {
        
        @Column(name = "course_id")
        private String courseId;
        
        @Column(name = "prerequisite_id")
        private String prerequisiteId;
        
        public CoursePrerequisiteId() {
        }
        
        public CoursePrerequisiteId(String courseId, String prerequisiteId) {
            this.courseId = courseId;
            this.prerequisiteId = prerequisiteId;
        }
        
        public String getCourseId() {
            return courseId;
        }
        
        public void setCourseId(String courseId) {
            this.courseId = courseId;
        }
        
        public String getPrerequisiteId() {
            return prerequisiteId;
        }
        
        public void setPrerequisiteId(String prerequisiteId) {
            this.prerequisiteId = prerequisiteId;
        }
        
        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            CoursePrerequisiteId that = (CoursePrerequisiteId) o;
            return Objects.equals(courseId, that.courseId) && 
                   Objects.equals(prerequisiteId, that.prerequisiteId);
        }
        
        @Override
        public int hashCode() {
            return Objects.hash(courseId, prerequisiteId);
        }
    }
}