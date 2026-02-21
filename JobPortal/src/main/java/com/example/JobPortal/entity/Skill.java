package com.example.JobPortal.entity;

import jakarta.persistence.*;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name="skill")
public class Skill {
    @Id @Column(name="skill_id")
    private int skillId;

    @Column(name="skill_name")
    private String skillName;

    @OneToMany(mappedBy = "skill") @JsonIgnore
    private List<JobSkill> jobSkills;

	public int getSkillId() {
		return skillId;
	}

	public void setSkillId(int skillId) {
		this.skillId = skillId;
	}

	public String getSkillName() {
		return skillName;
	}

	public void setSkillName(String skillName) {
		this.skillName = skillName;
	}

	public List<JobSkill> getJobSkills() {
		return jobSkills;
	}

	public void setJobSkills(List<JobSkill> jobSkills) {
		this.jobSkills = jobSkills;
	}

	@Override
	public String toString() {
		return "Skill [skillId=" + skillId + ", skillName=" + skillName + ", jobSkills=" + jobSkills + "]";
	}

    
}
