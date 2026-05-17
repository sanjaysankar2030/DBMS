package com.myapp.servlet;

import com.myapp.db.DBConnection;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import org.mindrot.jbcrypt.BCrypt;

/**
 * SignupServlet.java
 * -------------------
 * FLOW:
 *   1. User submits signup form (POST /signup)
 *   2. Check if email already exists
 *   3. Hash the password with BCrypt
 *   4. Insert new user into the database
 *   5. Redirect to login page
 */
@WebServlet("/signup")
public class SignupServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/signup.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name     = request.getParameter("name").trim();
        String email    = request.getParameter("email").trim().toLowerCase();
        String password = request.getParameter("password");

        if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {
            request.setAttribute("error", "All fields are required.");
            request.getRequestDispatcher("/signup.jsp").forward(request, response);
            return;
        }

        try (Connection conn = DBConnection.getConnection()) {

            // Check if email already registered
            PreparedStatement check = conn.prepareStatement("SELECT id FROM users WHERE email = ?");
            check.setString(1, email);
            ResultSet rs = check.executeQuery();
            if (rs.next()) {
                request.setAttribute("error", "This email is already registered. Please log in.");
                request.getRequestDispatcher("/signup.jsp").forward(request, response);
                return;
            }

            // Hash password and insert user
            String hashed = BCrypt.hashpw(password, BCrypt.gensalt());
            PreparedStatement insert = conn.prepareStatement(
                "INSERT INTO users (name, email, password) VALUES (?, ?, ?)"
            );
            insert.setString(1, name);
            insert.setString(2, email);
            insert.setString(3, hashed);
            insert.executeUpdate();

            response.sendRedirect(request.getContextPath() + "/login.jsp?msg=signup_success");

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Something went wrong: " + e.getMessage());
            request.getRequestDispatcher("/signup.jsp").forward(request, response);
        }
    }
}
