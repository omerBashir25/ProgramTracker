package com.programTracker.model;

import jakarta.persistence.*;

@Entity
@Table(name = "programs")
public class Program {
    
    @Id
    @Column(name = "program_id")
    private String programId;
    
    @Column(name = "program_name")
    private String programName;
    
    // Getters and Setters
    public String getProgramId() {
        return programId;
    }
    
    public void setProgramId(String programId) {
        this.programId = programId;
    }
    
    public String getProgramName() {
        return programName;
    }
    
    public void setProgramName(String programName) {
        this.programName = programName;
    }
}
