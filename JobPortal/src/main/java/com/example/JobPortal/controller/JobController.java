package com.example.JobPortal.controller;

import com.example.JobPortal.dto.JobResponse;
import com.example.JobPortal.entity.*;
import com.example.JobPortal.repository.*;
import com.example.JobPortal.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/jobs")
public class JobController {

    @Autowired private JobService jobService;
    @Autowired private UserRepository userRepository;
    @Autowired private SavedJobRepository savedJobRepository;
    @Autowired private AppliedJobRepository appliedJobRepository;

    @GetMapping
    public List<JobResponse> getAllJobs() { return jobService.getAllJobs(); }

    @GetMapping("/{id}")
    public JobResponse getJobById(@PathVariable int id) { return jobService.getJobById(id); }

    @PostMapping
    public Job saveJob(@RequestBody Job job) { return jobService.saveJob(job); }

    @DeleteMapping("/{id}")
    public void deleteJob(@PathVariable int id) { jobService.deleteJob(id); }

    @PostMapping("/{id}/save")
    public SavedJob saveJob(@PathVariable int id, @RequestParam Long userId) {
        Job job = jobService.findById(id);
        User user = userRepository.findById(userId).orElseThrow();
        SavedJob savedJob = new SavedJob();
        savedJob.setJob(job);
        savedJob.setUser(user);
        return savedJobRepository.save(savedJob);
    }

    @PostMapping("/{id}/apply")
    public AppliedJob applyJob(@PathVariable int id, @RequestParam Long userId) {
        Job job = jobService.findById(id);
        User user = userRepository.findById(userId).orElseThrow();
        AppliedJob appliedJob = new AppliedJob();
        appliedJob.setJob(job);
        appliedJob.setUser(user);
        appliedJob.setStatus("Applied");
        return appliedJobRepository.save(appliedJob);
    }
}
