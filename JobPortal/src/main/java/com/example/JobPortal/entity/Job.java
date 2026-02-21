package com.example.JobPortal.entity;

import jakarta.persistence.*;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;

@Entity
@Table(name="job")
public class Job {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Column(name="job_id")
    private int jobId;

    @Column(name="job_title") private String jobTitle;
    private String role;
    @Column(name="job_description") private String jobDescription;
    @Column(name="work_type") private String workType;
    private String location;
    private String country;
    @Column(name="min_salary") private int minSalary;
    @Column(name="max_salary") private int maxSalary;
    @Column(name="min_experience") private int minExperience;
    @Column(name="max_experience") private int maxExperience;

    @ManyToOne @JoinColumn(name="company_id") @JsonBackReference
    private Company company;

    @JsonManagedReference
    @OneToMany(mappedBy = "job", cascade = CascadeType.ALL, orphanRemoval = true, fetch=FetchType.LAZY)
    private List<JobSkill> jobSkills;

	public int getJobId() {
		return jobId;
	}

	public void setJobId(int jobId) {
		this.jobId = jobId;
	}

	public String getJobTitle() {
		return jobTitle;
	}

	public void setJobTitle(String jobTitle) {
		this.jobTitle = jobTitle;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public String getJobDescription() {
		return jobDescription;
	}

	public void setJobDescription(String jobDescription) {
		this.jobDescription = jobDescription;
	}

	public String getWorkType() {
		return workType;
	}

	public void setWorkType(String workType) {
		this.workType = workType;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public int getMinSalary() {
		return minSalary;
	}

	public void setMinSalary(int minSalary) {
		this.minSalary = minSalary;
	}

	public int getMaxSalary() {
		return maxSalary;
	}

	public void setMaxSalary(int maxSalary) {
		this.maxSalary = maxSalary;
	}

	public int getMinExperience() {
		return minExperience;
	}

	public void setMinExperience(int minExperience) {
		this.minExperience = minExperience;
	}

	public int getMaxExperience() {
		return maxExperience;
	}

	public void setMaxExperience(int maxExperience) {
		this.maxExperience = maxExperience;
	}

	public Company getCompany() {
		return company;
	}

	public void setCompany(Company company) {
		this.company = company;
	}

	public List<JobSkill> getJobSkills() {
		return jobSkills;
	}

	public void setJobSkills(List<JobSkill> jobSkills) {
		this.jobSkills = jobSkills;
	}

	@Override
	public String toString() {
		return "Job [jobId=" + jobId + ", jobTitle=" + jobTitle + ", role=" + role + ", jobDescription="
				+ jobDescription + ", workType=" + workType + ", location=" + location + ", country=" + country
				+ ", minSalary=" + minSalary + ", maxSalary=" + maxSalary + ", minExperience=" + minExperience
				+ ", maxExperience=" + maxExperience + ", company=" + company + ", jobSkills=" + jobSkills + "]";
	}

    
}
