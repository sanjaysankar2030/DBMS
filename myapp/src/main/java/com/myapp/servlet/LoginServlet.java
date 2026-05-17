package com.myapp.servlet;

import com.myapp.db.DBConnection;
import com.myapp.util.OTPUtil;
import com.myapp.util.SendEmail;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import org.mindrot.jbcrypt.BCrypt;

/**
 * LoginServlet.java
 * ------------------
 * FLOW:
 *   1. User submits login form (POST /login)
 *   2. Look up user by email
 *   3. Verify BCrypt password
 *   4. Generate OTP → send to email → store in session as "pending"
 *   5. Redirect to OTP verification page
 */
@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/login.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String email    = request.getParameter("email").trim().toLowerCase();
        String password = request.getParameter("password");

        if (email.isEmpty() || password.isEmpty()) {
            request.setAttribute("error", "Email and password are required.");
            request.getRequestDispatcher("/login.jsp").forward(request, response);
            return;
        }

        try (Connection conn = DBConnection.getConnection()) {

            PreparedStatement stmt = conn.prepareStatement(
                "SELECT id, name, password FROM users WHERE email = ?"
            );
            stmt.setString(1, email);
            ResultSet rs = stmt.executeQuery();

            if (!rs.next()) {
                request.setAttribute("error", "Invalid email or password.");
                request.getRequestDispatcher("/login.jsp").forward(request, response);
                return;
            }

            if (!BCrypt.checkpw(password, rs.getString("password"))) {
                request.setAttribute("error", "Invalid email or password.");
                request.getRequestDispatcher("/login.jsp").forward(request, response);
                return;
            }

            // ✅ Credentials valid — generate and email OTP
            String otp = OTPUtil.generateOTP(email);

            String emailBody =
                "<div style='font-family:Segoe UI,sans-serif;max-width:400px;margin:auto;" +
                "border:1px solid #e0e0e0;border-radius:12px;padding:32px;text-align:center;'>" +
                "<h2 style='color:#1976D2;'>Your Login OTP</h2>" +
                "<p style='color:#555;'>Use the code below to complete your login.</p>" +
                "<div style='font-size:40px;font-weight:700;letter-spacing:12px;" +
                "color:#1976D2;margin:24px 0;'>" + otp + "</div>" +
                "<p style='color:#999;font-size:13px;'>This code is valid for one use only.<br>" +
                "If you didn't request this, ignore this email.</p>" +
                "</div>";

            SendEmail.send(email, "Your Login OTP", emailBody);

            // Store pending login info in session (not fully logged in yet)
            HttpSession session = request.getSession();
            session.setAttribute("pendingUserId",   rs.getInt("id"));
            session.setAttribute("pendingUserName", rs.getString("name"));
            session.setAttribute("pendingUserEmail", email);

            response.sendRedirect(request.getContextPath() + "/verify-otp.jsp");

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Something went wrong. Please try again.");
            request.getRequestDispatcher("/login.jsp").forward(request, response);
        }
    }
}
