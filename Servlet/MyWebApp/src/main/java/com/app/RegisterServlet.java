package com.app;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        res.setContentType("text/html");

        String username = req.getParameter("username");
        String password = req.getParameter("password");

        // Hash the password before saving
        String hashedPassword = PasswordUtil.hashPassword(password);

        try {
            // 1️⃣ Get DB connection
            Connection con = DBConnection.getConnection();

            // 2️⃣ Prepare SQL query
            PreparedStatement ps =
                con.prepareStatement(
                    "INSERT INTO users(username, password) VALUES (?, ?)");

            // 3️⃣ Set values
            ps.setString(1, username);
            ps.setString(2, hashedPassword);

            // 4️⃣ Execute
            ps.executeUpdate();

            res.getWriter().println("✅ Registration Successful");

            // 5️⃣ Close resources
            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
            res.getWriter().println("❌ Registration Failed");
        }
    }
}
