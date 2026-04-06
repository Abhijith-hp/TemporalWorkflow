package com.dcob.dcobtemporal.model;

import java.util.function.Supplier;

/**
 * Represents one step in the workflow pipeline.
 *
 * Usage in workflow:
 *   new PipelineStep("collectContact", WorkflowState.WAITING_FOR_CONTACT, this::collectContact)
 *
 * Each step returns a String result. Return starting with "FAILED:" stops the pipeline.
 * Return null or any other string = success, pipeline continues.
 */
public class PipelineStep {
    private final String name;
    private final WorkflowState state;
    private final Supplier<String> action;

    public PipelineStep(String name, WorkflowState state, Supplier<String> action) {
        this.name = name;
        this.state = state;
        this.action = action;
    }

    public String getName() {
        return name;
    }

    public WorkflowState getState() {
        return state;
    }

    public String execute() {
        return action.get();
    }
}
