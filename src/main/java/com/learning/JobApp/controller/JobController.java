package com.learning.JobApp.controller;

import com.learning.JobApp.model.JobPost;
import com.learning.JobApp.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class JobController {

    @Autowired
    JobService jobService;

    @GetMapping({"/", "home"})
    public String home(){
        System.out.println("home");
        return "home";
    }

    @GetMapping("addjob")
    public String addjob(){
        return "addjob";
    }

    @PostMapping("handleForm")
    public String handleForm(JobPost jobPost){
        jobService.addJob(jobPost);
        return "success";
    }

    @GetMapping("viewalljobs")
    public List<JobPost> viewalljobs(Model m){
        List<JobPost> jobs = jobService.getAllJobs();
        m.addAttribute("jobPosts",jobs);
        return jobs;
    }

    @GetMapping("loaddata")
    public String loadData(Model m){
        jobService.saveAllJobs();
        return "success";
    }

    @DeleteMapping("deletejob/{jobId}")
    public String deleteJob(@PathVariable("jobId") Integer keyword){
        jobService.deleteJob(keyword);
        return "success";
    }

    @GetMapping("search/{keyword}")
    public List<JobPost> searchJob(@PathVariable("keyword") String keyword){
        return jobService.searchJobs(keyword);
    }
}