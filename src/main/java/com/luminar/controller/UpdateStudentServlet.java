package com.luminar.controller;

import java.io.IOException;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.luminar.dao.StudentDAO;

@WebServlet("/updateStudent")
public class UpdateStudentServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        int id = Integer.parseInt(request.getParameter("studentId"));
        String name = request.getParameter("name");
        String contact = request.getParameter("contact");
        String qualification = request.getParameter("qualification");
        int age = Integer.parseInt(request.getParameter("age"));
        int batchId = Integer.parseInt(request.getParameter("batchId"));

        new StudentDAO().updateStudent(id, name, contact, qualification, age, batchId);
        response.sendRedirect("academics/studentList.jsp");
    }
}

