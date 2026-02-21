package com.example.JobPortal.repository;

import com.example.JobPortal.entity.Job;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface JobRepository extends JpaRepository<Job, Integer> {
    List<Job> findByJobTitleContainingIgnoreCase(String title);
    List<Job> findByCompany_CompanyNameContainingIgnoreCase(String company);
    List<Job> findByLocationContainingIgnoreCase(String location);
    List<Job> findByMinSalaryGreaterThanEqualAndMaxSalaryLessThanEqual(int minExperience, int maxExperience);
    List<Job> findByMinExperienceLessThanEqualAndMaxExperienceGreaterThanEqual(int minExperience,int maxExperience);
}
