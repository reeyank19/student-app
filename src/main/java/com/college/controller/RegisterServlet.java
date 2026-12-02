package com.college.controller;

import com.college.model.Student;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    @SuppressWarnings("unchecked")
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String course = request.getParameter("course");
        if (name == null || name.isBlank() || email == null || email.isBlank()
                || course == null || course.isBlank()) {
            request.setAttribute("error", "Please fill in all fields.");
            request.getRequestDispatcher("/register.jsp").forward(request, response);
            return;
        }
        HttpSession session = request.getSession();
        List<Student> students = (List<Student>) session.getAttribute("students");
        if (students == null) { students = new ArrayList<>(); session.setAttribute("students", students); }
        students.add(new Student(name.trim(), email.trim(), course));
        request.setAttribute("student", students.get(students.size() - 1));
        request.getRequestDispatcher("/registration-success.jsp").forward(request, response);
    }
}
