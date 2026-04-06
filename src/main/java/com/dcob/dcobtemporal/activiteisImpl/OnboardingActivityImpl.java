package com.dcob.dcobtemporal.activiteisImpl;

import com.dcob.dcobtemporal.activities.OnboardingActivity;

public class OnboardingActivityImpl implements OnboardingActivity {

    @Override
    public String sendWelcomeEmail(String email) {
        System.out.println("Sending welcome email to: " + email);
        // Simulate email sending
        return "Welcome email sent to " + email;
    }

    @Override
    public String createUserProfile(String email, String mobile) {
        System.out.println("Creating user profile for: " + email + ", mobile: " + mobile);
        // Simulate profile creation
        return "Profile created for " + email;
    }
}
