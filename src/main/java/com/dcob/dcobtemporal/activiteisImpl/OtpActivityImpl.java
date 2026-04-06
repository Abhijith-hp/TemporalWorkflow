package com.dcob.dcobtemporal.activiteisImpl;

import com.dcob.dcobtemporal.activities.OtpActivity;

public class OtpActivityImpl implements OtpActivity {

    @Override
    public String sendOtp(String email, String mobile) {
        String otp = "1234"; // sample OTP

        System.out.println("Sending OTP to:");
        System.out.println("Mobile: " + mobile);
        System.out.println("Email: " + email);
        System.out.println("OTP: " + otp);

        return otp;
     
    }

    @Override
    public boolean verifyOtp(String enteredOtp, String actualOtp) {
        if (enteredOtp == null || actualOtp == null) {
            return false;
        }
        return enteredOtp.equals(actualOtp);
    }
       
}
                                  