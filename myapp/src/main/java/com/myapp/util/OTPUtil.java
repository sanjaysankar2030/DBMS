package com.myapp.util;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/**
 * OTPUtil.java
 * -------------
 * Generates and verifies 6-digit OTPs.
 * OTPs are stored in memory mapped to the user's email.
 * Each OTP is deleted immediately after successful verification (one-time use).
 */
public class OTPUtil {

    private static final Map<String, String> otpStore = new HashMap<>();

    /** Generate a 6-digit OTP and store it against the email. */
    public static String generateOTP(String email) {
        String otp = String.format("%06d", new Random().nextInt(999999));
        otpStore.put(email, otp);
        return otp;
    }

    /** Returns true if the entered OTP matches, then removes it. */
    public static boolean verifyOTP(String email, String enteredOTP) {
        String stored = otpStore.get(email);
        if (stored != null && stored.equals(enteredOTP)) {
            otpStore.remove(email);
            return true;
        }
        return false;
    }
}
