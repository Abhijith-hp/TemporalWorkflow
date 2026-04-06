package com.dcob.dcobtemporal.workflowsImpl;

import com.dcob.dcobtemporal.workflows.EarningWorkFlow;

public class EarningWorkFlowImpl implements EarningWorkFlow{
    
    private double total = 0.0;
    private boolean finalized = false;
    private String state = "STARTED";


    @Override
    public double calculateEarnings(String userId) {
        state = "INITIALIZED";
        System.out.println("Calculating earnings for user: " + userId); 
        Workflow.await(() -> finalized);
        state = "COMPLETED";
        return total;
    }
   @Override
    public void addEarnings(double amount) {
        if (!finalized) {
            total += amount;
            System.out.println("Added earnings: " + amount + ", Total: " + total);
        } else {
            System.out.println("Cannot add earnings, already finalized.");
        }
    }

    @Override
    public void finalizeEarnings() {
        finalized = true;
        System.out.println("Earnings finalized. Total: " + total);
    }

    @Override
    public String getEarningsStatus() {
        return state;
    }
                    
    @Override
    public double getCurrentEarnings() {
        return total;
    }

    
}
