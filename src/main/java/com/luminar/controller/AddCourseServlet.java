package com.luminar.controller;

import java.io.IOException;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.luminar.dao.CourseDAO;

@WebServlet("/addCourse")
public class AddCourseServlet extends HttpServlet {
	
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        String courseName = request.getParameter("courseName");
        new CourseDAO().addCourse(courseName);
        response.sendRedirect("admin/course.jsp");
    }
}
