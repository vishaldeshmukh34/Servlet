package com.student;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/StudentServlet")
public class StudentServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        String roll = request.getParameter("roll");
        String name = request.getParameter("name");
        String course = request.getParameter("course");

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<h2>Student Registered</h2>");
        out.println("Roll: " + roll + "<br>");
        out.println("Name: " + name + "<br>");
        out.println("Course: " + course);
    }
}
