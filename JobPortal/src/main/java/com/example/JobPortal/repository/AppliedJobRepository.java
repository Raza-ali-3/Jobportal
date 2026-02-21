package com.example.JobPortal.repository;

import com.example.JobPortal.entity.AppliedJob;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AppliedJobRepository extends JpaRepository<AppliedJob, Long> {
   
	List<AppliedJob> findByUserId(Long userId);
}
