package com.example.JobPortal.service;

import com.example.JobPortal.dto.JobResponse;
import com.example.JobPortal.entity.Job;
import com.example.JobPortal.repository.JobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class JobService {

    @Autowired
    private JobRepository jobRepository;

    public List<JobResponse> getAllJobs() {
        return jobRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public JobResponse getJobById(int id) {
        return jobRepository.findById(id)
                .map(this::convertToDTO)
                .orElse(null);
    }

    public Job saveJob(Job job) {
        return jobRepository.save(job);
    }

    public void deleteJob(int id) {
        jobRepository.deleteById(id);
    }

    public Job findById(int id) {
        return jobRepository.findById(id).orElseThrow();
    }

    private JobResponse convertToDTO(Job job) {
        JobResponse dto = new JobResponse();
        dto.setJobId(job.getJobId());
        dto.setJobTitle(job.getJobTitle());
        dto.setLocation(job.getLocation());
        dto.setCountry(job.getCountry());
        dto.setRole(job.getRole());
        dto.setWorkType(job.getWorkType());
        dto.setMinSalary(job.getMinSalary());
        dto.setMaxSalary(job.getMaxSalary());
        dto.setMinExperience(job.getMinExperience());
        dto.setMaxExperience(job.getMaxExperience());

        if (job.getCompany() != null) {
            dto.setCompanyName(job.getCompany().getCompanyName());
        }
        if (job.getJobSkills() != null) {
            dto.setSkills(job.getJobSkills().stream()
                    .map(js -> js.getSkill().getSkillName())
                    .collect(Collectors.toList()));
        }
        return dto;
    }
}
