package com.college.controller;

import com.college.dao.MarkDAO;
import com.college.model.Mark;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/marks")
public class MarksController extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("marks", MarkDAO.getAll());
        request.getRequestDispatcher("/WEB-INF/views/marks.jsp").forward(request, response);
    }
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        try {
            String name = request.getParameter("name");
            String subject = request.getParameter("subject");
            int score = Integer.parseInt(request.getParameter("score"));
            if (name == null || name.isBlank() || subject == null || subject.isBlank() || score < 0 || score > 100)
                throw new IllegalArgumentException();
            MarkDAO.add(new Mark(name.trim(), subject.trim(), score));
            response.sendRedirect(request.getContextPath() + "/marks");
        } catch (RuntimeException ex) {
            request.setAttribute("error", "Enter a name, subject and a mark from 0 to 100.");
            request.setAttribute("marks", MarkDAO.getAll());
            request.getRequestDispatcher("/WEB-INF/views/marks.jsp").forward(request, response);
        }
    }
}
