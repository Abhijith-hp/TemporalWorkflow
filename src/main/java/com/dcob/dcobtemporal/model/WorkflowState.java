package com.dcob.dcobtemporal.model;

public enum WorkflowState {
    STARTED,
    WAITING_FOR_CONTACT,
    CONTACT_RECEIVED,
    OTP_SENT,
    WAITING_FOR_OTP,
    OTP_VERIFIED,
    PARALLEL_ACTIVITIES_RUNNING,
    COMPLETED,
    FAILED
}
