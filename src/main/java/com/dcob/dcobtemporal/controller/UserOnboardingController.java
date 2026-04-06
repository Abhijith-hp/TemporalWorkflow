package com.dcob.dcobtemporal.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.dcob.dcobtemporal.services.UserOnboardingService;

@RestController
@RequestMapping("/workflow")
public class UserOnboardingController {

    @Autowired
    private UserOnboardingService service;

    @PostMapping("/start")
    public String startWorkflow() {
        return service.startWorkFlow();
    }

    @PostMapping("/contact")
    public String submitContact(
            @RequestParam String workflowId,
            @RequestParam String email,
            @RequestParam String mobile
    ) {
        service.submitContact(workflowId, email, mobile);
        return "Contact submitted successfully";
    }

    @PostMapping("/otp")
    public String submitOtp(
            @RequestParam String workflowId,
            @RequestParam String otp
    ) {
        service.submitOtp(workflowId, otp);
        return "OTP submitted successfully";
    }

    @GetMapping("/state")
    public Map<String, Object> getWorkflowState(@RequestParam String workflowId) {
        return service.getWorkflowState(workflowId);
    }
}
