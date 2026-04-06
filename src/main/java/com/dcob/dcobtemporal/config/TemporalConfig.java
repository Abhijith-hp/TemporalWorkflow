package com.dcob.dcobtemporal.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.dcob.dcobtemporal.activiteisImpl.OnboardingActivityImpl;
import com.dcob.dcobtemporal.activiteisImpl.OtpActivityImpl;
import com.dcob.dcobtemporal.workflowsImpl.UserOnboardingWorkFlowImpl;

import io.temporal.client.WorkflowClient;
import io.temporal.serviceclient.WorkflowServiceStubs;
import io.temporal.serviceclient.WorkflowServiceStubsOptions;
import io.temporal.worker.Worker;
import io.temporal.worker.WorkerFactory;

@Configuration
public class TemporalConfig {

    @Bean
    public WorkflowServiceStubs serviceStubs() {
        return WorkflowServiceStubs.newServiceStubs(
                WorkflowServiceStubsOptions.getDefaultInstance());
    }

    @Bean
    public WorkflowClient workflowClient(WorkflowServiceStubs serviceStubs) {
        return WorkflowClient.newInstance(serviceStubs);
    }

    @Bean(initMethod = "start")
    public WorkerFactory workerFactory(WorkflowClient client) {
        WorkerFactory factory = WorkerFactory.newInstance(client);
        Worker worker = factory.newWorker("Queue");
        worker.registerWorkflowImplementationTypes(UserOnboardingWorkFlowImpl.class);
        worker.registerActivitiesImplementations(
                new OtpActivityImpl(),
                new OnboardingActivityImpl()
        );
        return factory;
    }
}
