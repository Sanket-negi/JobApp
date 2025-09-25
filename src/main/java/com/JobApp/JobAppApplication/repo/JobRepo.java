package com.JobApp.JobAppApplication.repo;

import com.JobApp.JobAppApplication.model.JobPost;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class JobRepo {
    List<JobPost> jobs = new ArrayList<>(Arrays.asList(
            new JobPost(1,"Java Dev","Must have good exp in core java",3,new ArrayList<>(Arrays.asList("java", "DS")));
            new JobPost(2,"React Dev","Must have good knowledge of javascript and react");
            new JobPost(3,"Python Dev","Must have good exp in core python & async programming");
            new JobPost(4,"Software Dev","Must have good exp in Software principles");
    ));
    public void addJob(JobPost job) {
        jobs.add(job);
        System.out.println(jobs);
    }

    public List<JobPost> getAllJobs() {
        return jobs;
    }
}
