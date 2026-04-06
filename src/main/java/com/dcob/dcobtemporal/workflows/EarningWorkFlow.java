package com.dcob.dcobtemporal.workflows;

import io.temporal.workflow.WorkflowInterface;
import io.temporal.workflow.WorkflowMethod;

@WorkflowInterface
public interface EarningWorkFlow {

    @WorkflowMethod
    double calculateEarnings(String userId);
}
