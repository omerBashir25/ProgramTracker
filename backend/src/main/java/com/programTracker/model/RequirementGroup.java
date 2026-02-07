package com.programTracker.model;

import jakarta.persistence.*;

@Entity
@Table(name = "requirement_groups")
public class RequirementGroup {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "group_id")
    private Integer groupId;
    
    @Column(name = "program_id")
    private String programId;
    
    @Column(name = "group_name")
    private String groupName;
    
    @Column(name = "required_count")
    private Integer requiredCount;
    
    // Getters and Setters
    public Integer getGroupId() {
        return groupId;
    }
    
    public void setGroupId(Integer groupId) {
        this.groupId = groupId;
    }
    
    public String getProgramId() {
        return programId;
    }
    
    public void setProgramId(String programId) {
        this.programId = programId;
    }
    
    public String getGroupName() {
        return groupName;
    }
    
    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }
    
    public Integer getRequiredCount() {
        return requiredCount;
    }
    
    public void setRequiredCount(Integer requiredCount) {
        this.requiredCount = requiredCount;
    }
}