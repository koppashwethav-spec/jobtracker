package com.jobtracker.backend.controller;


import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jobtracker.backend.entity.Job;
import com.jobtracker.backend.service.JobService;


@RestController
@RequestMapping("/jobs")
@CrossOrigin
public class JobController {


    private final JobService jobService;


    public JobController(JobService jobService){

        this.jobService = jobService;
    }



    @GetMapping
    public List<Job> getJobs(){

        return jobService.getAllJobs();
    }



    @PostMapping
    public Job addJob(@RequestBody Job job){

        return jobService.saveJob(job);
    }



    @PutMapping("/{id}")
    public Job updateJob(
            @PathVariable Long id,
            @RequestBody Job job){

        return jobService.updateJob(id,job);
    }



    @DeleteMapping("/{id}")
    public String deleteJob(
            @PathVariable Long id){

        return jobService.deleteJob(id);
    }

}