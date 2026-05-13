package com.jobportal.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.jobportal.model.User;
import com.jobportal.service.JobService;

@Controller

public class JobController {

    @Autowired
    private JobService jobService;

    @GetMapping("/jobs")
    public String jobsPage(Model model) {
    	model.addAttribute("jobs",jobService.getAllJobs());
        return "jobs";
    }
    
	@PostMapping("/applyJob")
    public String  applyJob(@RequestParam int jobId) {
	System.out.println("Applied Job ID: "+jobId);
	return  "redirect:/jobs";
}
}