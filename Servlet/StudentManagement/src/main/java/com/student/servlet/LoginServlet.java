package com.student.servlet;

import java.io.IOException;
import java.sql.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/studentdb",
                    "root",
                    "vishal#123");   // put your MySQL password here

            PreparedStatement ps = con.prepareStatement(
                    "SELECT * FROM students WHERE email=? AND password=?");
            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                // session create
                HttpSession session = request.getSession();
                session.setAttribute("name", rs.getString("name"));

                // go to next page
                response.sendRedirect("home.jsp");

            } else {

                // back to login page with message
                response.sendRedirect("login.jsp?msg=Invalid Credentials");
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
