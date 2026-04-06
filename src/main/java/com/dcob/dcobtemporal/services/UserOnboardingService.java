package com.dcob.dcobtemporal.services;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dcob.dcobtemporal.workflows.UserOnboardingWorkFlow;

import io.temporal.client.WorkflowClient;
import io.temporal.client.WorkflowOptions;
import io.temporal.client.WorkflowStub;

@Service
public class UserOnboardingService {

    @Autowired
    private WorkflowClient workflowClient;

    private static final String TASK_QUEUE = "Queue";

    public String startWorkFlow() {
        UserOnboardingWorkFlow workflow = workflowClient.newWorkflowStub(
                UserOnboardingWorkFlow.class, WorkflowOptions.newBuilder()
                        .setTaskQueue(TASK_QUEUE)
                        .setWorkflowId("user-onboarding-workflow-" + System.currentTimeMillis())
                        .build()
        );
        WorkflowClient.start(workflow::startProcess);
        return WorkflowStub.fromTyped(workflow).getExecution().getWorkflowId();
    }

    public void submitContact(String workflowId, String email, String mobile) {
        UserOnboardingWorkFlow workflow = workflowClient.newWorkflowStub(UserOnboardingWorkFlow.class, workflowId);
        workflow.submitContact(email, mobile);
    }

    public void submitOtp(String workflowId, String otp) {
        UserOnboardingWorkFlow workFlow = workflowClient.newWorkflowStub(UserOnboardingWorkFlow.class, workflowId);
        workFlow.submitOtp(otp);
    }

    public Map<String, Object> getWorkflowState(String workflowId) {
        UserOnboardingWorkFlow workflow = workflowClient.newWorkflowStub(UserOnboardingWorkFlow.class, workflowId);
        Map<String, Object> state = new HashMap<>();
        state.put("currentState", workflow.getCurrentState());
        state.put("otpRetryCount", workflow.getOtpRetryCount());
        return state;
    }
}
