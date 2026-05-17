package com.myapp.servlet;

import com.myapp.util.OTPUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

/**
 * VerifyOTPServlet.java
 * ----------------------
 * FLOW:
 *   1. User submits OTP from verify-otp.jsp (POST /verify-otp)
 *   2. Check OTP against stored value via OTPUtil
 *   3. If correct → promote pending session to full login → redirect to dashboard
 *   4. If wrong   → show error on verify-otp.jsp
 */
@WebServlet("/verify-otp")
public class VerifyOTPServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        // Guard: no pending login → back to login page
        if (session == null || session.getAttribute("pendingUserEmail") == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        String email      = (String) session.getAttribute("pendingUserEmail");
        String enteredOTP = request.getParameter("otp").trim();

        if (OTPUtil.verifyOTP(email, enteredOTP)) {

            // ✅ OTP correct — complete the login
            session.setAttribute("userId",    session.getAttribute("pendingUserId"));
            session.setAttribute("userName",  session.getAttribute("pendingUserName"));
            session.setAttribute("userEmail", email);

            // Remove pending markers
            session.removeAttribute("pendingUserId");
            session.removeAttribute("pendingUserName");
            session.removeAttribute("pendingUserEmail");

            response.sendRedirect(request.getContextPath() + "/dashboard.jsp");

        } else {
            request.setAttribute("error", "Invalid OTP. Please try again.");
            request.getRequestDispatcher("/verify-otp.jsp").forward(request, response);
        }
    }
}
