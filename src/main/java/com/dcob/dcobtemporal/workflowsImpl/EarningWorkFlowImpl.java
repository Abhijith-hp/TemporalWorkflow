package com.dcob.dcobtemporal.workflowsImpl;

import com.dcob.dcobtemporal.workflows.EarningWorkFlow;

public class EarningWorkFlowImpl implements EarningWorkFlow{

    @Override
    public double calculateEarnings(String userId) {
        // Simulate earnings calculation logic
        return Math.random() * 1000; // Placeholder for actual calculation
    }
    
}
