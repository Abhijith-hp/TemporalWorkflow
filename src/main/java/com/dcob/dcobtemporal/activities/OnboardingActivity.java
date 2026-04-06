package com.dcob.dcobtemporal.activities;

import io.temporal.activity.ActivityInterface;

@ActivityInterface
public interface OnboardingActivity {

   
    String sendWelcomeEmail(String email);

    String createUserProfile(String email, String mobile);

   
}
