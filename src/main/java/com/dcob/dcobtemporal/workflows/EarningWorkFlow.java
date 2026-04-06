package com.dcob.dcobtemporal.workflows;

import io.temporal.workflow.QueryMethod;
import io.temporal.workflow.SignalMethod;
import io.temporal.workflow.WorkflowInterface;
import io.temporal.workflow.WorkflowMethod;

@WorkflowInterface
public interface EarningWorkFlow {

    @WorkflowMethod
    double calculateEarnings(String userId);

    @SignalMethod
    void addEarnings(double amount);

    @SignalMethod
    void finalizeEarnings();

    @QueryMethod
    String getEarningsStatus();

    @QueryMethod
    double getCurrentEarnings();
}
