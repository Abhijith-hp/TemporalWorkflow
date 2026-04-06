package com.dcob.dcobtemporal.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.dcob.dcobtemporal.services.EarningService;

@RestController
@RequestMapping("/earnings")
public class EarningController {

    @Autowired
    private EarningService earningService;

    @PostMapping("/add")
    public String add(@RequestParam String workflowId,
                      @RequestParam double amount) {

        earningService.addEarnings(workflowId, amount);
        return "Earnings added";
    }

    @PostMapping("/finalize")
    public String finalize(@RequestParam String workflowId) {

        earningService.finalizeEarnings(workflowId);
        return "Earnings finalized";
    }

    @GetMapping("/status")
    public String status(@RequestParam String workflowId) {

        return earningService.getStatus(workflowId);
    }

    @GetMapping("/total")
    public double total(@RequestParam String workflowId) {

        return earningService.getTotal(workflowId);
    }

    @PostMapping("/complete")
    public String complete(@RequestParam String workflowId) {

        earningService.completeWorkflow(workflowId);
        return "Workflow completed";
    }
}
