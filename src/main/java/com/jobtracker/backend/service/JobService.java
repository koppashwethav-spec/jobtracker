package com.jobtracker.backend.service;


import java.util.List;

import org.springframework.stereotype.Service;

import com.jobtracker.backend.entity.Job;
import com.jobtracker.backend.repository.JobRepository;


@Service
public class JobService {


    private final JobRepository jobRepository;


    public JobService(JobRepository jobRepository){
        this.jobRepository = jobRepository;
    }


    public List<Job> getAllJobs(){

        return jobRepository.findAll();
    }



    public Job saveJob(Job job){

        return jobRepository.save(job);
    }



    public Job updateJob(Long id, Job newJob){

        Job oldJob = jobRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Job not found"));


        oldJob.setCompany(newJob.getCompany());
        oldJob.setRole(newJob.getRole());
        oldJob.setStatus(newJob.getStatus());
        oldJob.setAppliedDate(newJob.getAppliedDate());


        return jobRepository.save(oldJob);
    }



    public String deleteJob(Long id){

        jobRepository.deleteById(id);

        return "Deleted Successfully";
    }

}