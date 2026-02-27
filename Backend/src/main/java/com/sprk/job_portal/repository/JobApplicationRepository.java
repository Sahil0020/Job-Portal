package com.sprk.job_portal.repository;

import com.sprk.job_portal.entity.Job;
import com.sprk.job_portal.entity.JobApplication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JobApplicationRepository extends JpaRepository<JobApplication,Long> {

    List<JobApplication> findByCandidate_uId(Long uId);
    List<JobApplication> findByJob_JobId(Long JobId);
}
