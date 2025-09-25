package com.JobApp.JobAppApplication.service;

import com.JobApp.JobAppApplication.model.JobPost;
import com.JobApp.JobAppApplication.repo.JobRepo;

import java.util.List;

public class JobService {

    private JobRepo repo;

    public void addJob(JobPost jobPost){
        repo.addJob(jobPost);
    }
    public List<JobPost> getAllJobs(){
        return repo.getAllJobs();
    }
}
