package com.programTracker.model;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.Objects;

@Entity
@Table(name = "requirement_group_courses")
public class RequirementGroupCourse {
    
    @EmbeddedId
    private RequirementGroupCourseId id;
    
    // Getters and Setters
    public RequirementGroupCourseId getId() {
        return id;
    }
    
    public void setId(RequirementGroupCourseId id) {
        this.id = id;
    }
    
    // Composite Key Class
    @Embeddable
    public static class RequirementGroupCourseId implements Serializable {
        
        @Column(name = "group_id")
        private Integer groupId;
        
        @Column(name = "course_id")
        private String courseId;
        
        // Constructors
        public RequirementGroupCourseId() {
        }
        
        public RequirementGroupCourseId(Integer groupId, String courseId) {
            this.groupId = groupId;
            this.courseId = courseId;
        }
        
        // Getters and Setters
        public Integer getGroupId() {
            return groupId;
        }
        
        public void setGroupId(Integer groupId) {
            this.groupId = groupId;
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
            RequirementGroupCourseId that = (RequirementGroupCourseId) o;
            return Objects.equals(groupId, that.groupId) && 
                   Objects.equals(courseId, that.courseId);
        }
        
        @Override
        public int hashCode() {
            return Objects.hash(groupId, courseId);
        }
    }
}
