package com.dcob.dcobtemporal.workflowsImpl;

import java.time.Duration;
import com.dcob.dcobtemporal.activities.OnboardingActivity;
import com.dcob.dcobtemporal.activities.OtpActivity;
import com.dcob.dcobtemporal.model.WorkflowState;
import com.dcob.dcobtemporal.workflows.UserOnboardingWorkFlow;

import io.temporal.activity.ActivityOptions;
import io.temporal.workflow.Async;
import io.temporal.workflow.Promise;
import io.temporal.workflow.Workflow;

public class UserOnboardingWorkFlowImpl implements UserOnboardingWorkFlow {

    private static final int MAX_OTP_RETRIES = 3;

   
    private WorkflowState currentState = WorkflowState.STARTED;
    private String email;
    private String mobile;
    private String otp;
    private boolean contactSubmitted = false;
    private boolean otpSubmitted = false;
    private int otpRetryCount = 0;

  
    private final OtpActivity otpActivity = Workflow.newActivityStub(OtpActivity.class,
            ActivityOptions.newBuilder()
                    .setStartToCloseTimeout(Duration.ofSeconds(10))
                    .build()
    );

    private final OnboardingActivity onboardingActivity = Workflow.newActivityStub(OnboardingActivity.class,
            ActivityOptions.newBuilder()
                    .setStartToCloseTimeout(Duration.ofSeconds(30))
                    .build()
    );

    @Override
    public String startProcess() {
        System.out.println("Workflow started with ID: " + Workflow.getInfo().getWorkflowId());

       
        currentState = WorkflowState.WAITING_FOR_CONTACT;
        Workflow.await(() -> contactSubmitted);
        currentState = WorkflowState.CONTACT_RECEIVED;
        System.out.println("Received Email: " + email + ", Mobile: " + mobile);

       
        boolean otpVerified = false;
        while (!otpVerified && otpRetryCount < MAX_OTP_RETRIES) {
            
            currentState = WorkflowState.OTP_SENT;
            String generatedOtp = otpActivity.sendOtp(email, mobile);
            System.out.println("OTP sent (attempt " + (otpRetryCount + 1) + ")");

         
            otp = null;
            otpSubmitted = false;

           
            currentState = WorkflowState.WAITING_FOR_OTP;
            Workflow.await(() -> otpSubmitted);

          
            boolean isValid = otpActivity.verifyOtp(otp, generatedOtp);
            otpRetryCount++;

            if (isValid) {
                otpVerified = true;
                currentState = WorkflowState.OTP_VERIFIED;
                System.out.println("OTP Verified (attempt " + otpRetryCount + ")");
            } else {
                System.out.println("OTP Failed (attempt " + otpRetryCount + "/" + MAX_OTP_RETRIES + ") — reverting to OTP entry");
                
            }
        }

        if (!otpVerified) {
            currentState = WorkflowState.FAILED;
            System.out.println("OTP verification failed after " + MAX_OTP_RETRIES + " attempts");
            return "FAILED: OTP verification failed after " + MAX_OTP_RETRIES + " attempts";
        }


        currentState = WorkflowState.PARALLEL_ACTIVITIES_RUNNING;
        System.out.println("Starting parallel onboarding activities...");

        Promise<String> welcomeEmailPromise = Async.function(() -> onboardingActivity.sendWelcomeEmail(email));
        Promise<String> createProfilePromise = Async.function(() -> onboardingActivity.createUserProfile(email, mobile));


        Promise.allOf(welcomeEmailPromise, createProfilePromise).get();

        String emailResult = welcomeEmailPromise.get();
        String profileResult = createProfilePromise.get();
        System.out.println("Parallel results: " + emailResult + " | " + profileResult);

       EarningsWorkflow earningWorkflow = Workflow.newChildWorkflowStub(EarningsWorkflow.class,ChildWorkflowOptions.newBuilder().setTaskQueue("Queue").setWorkflowId("EarningsWorkflow_" + email).build());

       Promise<Double> earningsPromise = Async.function(() -> earningWorkflow.calculateEarnings(email));
       System.out.println("Waiting for earnings calculation...");
    //    earningWorkflow.addEarnings(100.0);
    //    earningWorkflow.addEarnings(50.0);
       earningWorkflow.finalizeEarnings();
       double earnings = earningsPromise.get();
       System.out.println("Earnings calculated: " + earnings);
       currentState = WorkflowState.COMPLETED;
       System.out.println("Workflow completed successfully");
       return "COMPLETED: " + emailResult + " | " + profileResult;
    }



    @Override
    public void submitContact(String email, String mobile) {
        this.email = email;
        this.mobile = mobile;
        this.contactSubmitted = true;
    }

    @Override
    public void submitOtp(String otp) {
        this.otp = otp;
        this.otpSubmitted = true;
    }

    

    @Override
    public String getCurrentState() {
        this.otpSubmitted=false;
        this.otp = "1256";
        return currentState.name();
    }

    @Override
    public int getOtpRetryCount() {
        return otpRetryCount;
    }
}
