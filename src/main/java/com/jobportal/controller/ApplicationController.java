package com.jobportal.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import com.jobportal.model.Application;
import com.jobportal.service.ApplicationService;

@Controller

public class ApplicationController {

    @Autowired
    private ApplicationService applicationService;

   public String applyJob(@RequestParam int jobId) {
	   int userId=1;
	   Application app = new Application(userId,jobId);
	   
	   applicationService.saveApplication(app);
	   System.out.println("Saved Application for job ID: "+jobId);
	   return "redirect :/jobs";
   }
}
