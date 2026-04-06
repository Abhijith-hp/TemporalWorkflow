package com.dcob.dcobtemporal.workflows;

import io.temporal.workflow.QueryMethod;
import io.temporal.workflow.SignalMethod;
import io.temporal.workflow.WorkflowInterface;
import io.temporal.workflow.WorkflowMethod;

@WorkflowInterface
public interface UserOnboardingWorkFlow {
    @WorkflowMethod
    String startProcess();

    @SignalMethod
    void submitContact(String email, String mobile);

    @SignalMethod
    void submitOtp(String otp);

    @QueryMethod
    String getCurrentState();

    @QueryMethod
    int getOtpRetryCount();
}
