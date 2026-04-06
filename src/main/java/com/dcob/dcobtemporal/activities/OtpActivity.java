package com.dcob.dcobtemporal.activities;

import io.temporal.activity.ActivityInterface;

@ActivityInterface
public interface OtpActivity {

        String sendOtp(String email, String mobile);
    
        boolean verifyOtp(String enteredOtp, String actualOtp);
}
