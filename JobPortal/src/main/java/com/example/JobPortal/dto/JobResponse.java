package com.example.JobPortal.dto;

import java.util.List;

public class JobResponse {

    private int jobId;
    private String jobTitle;
    private String location;
    private String country;
    private String role;
    private String workType;
    private int minSalary;
    private int maxSalary;
    private int minExperience;
    private int maxExperience;

    private String companyName;      
    private List<String> skills;     

    // Getters and Setters
    public int getJobId() { return jobId; }
    public void setJobId(int jobId) { this.jobId = jobId; }

    public String getJobTitle() { return jobTitle; }
    public void setJobTitle(String jobTitle) { this.jobTitle = jobTitle; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public String getWorkType() { return workType; }
    public void setWorkType(String workType) { this.workType = workType; }

    public int getMinSalary() { return minSalary; }
    public void setMinSalary(int minSalary) { this.minSalary = minSalary; }

    public int getMaxSalary() { return maxSalary; }
    public void setMaxSalary(int maxSalary) { this.maxSalary = maxSalary; }

    public int getMinExperience() { return minExperience; }
    public void setMinExperience(int minExperience) { this.minExperience = minExperience; }

    public int getMaxExperience() { return maxExperience; }
    public void setMaxExperience(int maxExperience) { this.maxExperience = maxExperience; }

    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }

    public List<String> getSkills() { return skills; }
    public void setSkills(List<String> skills) { this.skills = skills; }

    @Override
    public String toString() {
        return "JobResponse{" +
                "jobId=" + jobId +
                ", jobTitle='" + jobTitle + '\'' +
                ", location='" + location + '\'' +
                ", country='" + country + '\'' +
                ", role='" + role + '\'' +
                ", workType='" + workType + '\'' +
                ", minSalary=" + minSalary +
                ", maxSalary=" + maxSalary +
                ", minExperience=" + minExperience +
                ", maxExperience=" + maxExperience +
                ", companyName='" + companyName + '\'' +
                ", skills=" + skills +
                '}';
    }
}
