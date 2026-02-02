package com.luminar.controller;

import java.io.IOException;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.luminar.dao.ExamStudentAllocationDAO;

@WebServlet("/allocateStudents")
public class AllocateStudentsServlet extends HttpServlet {

   
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws IOException {

        int examId = Integer.parseInt(request.getParameter("examId"));
        String[] studentIds = request.getParameterValues("studentIds");

        ExamStudentAllocationDAO dao =
            new ExamStudentAllocationDAO();

        if (studentIds != null) {
            for (String sid : studentIds) {
                dao.allocateStudent(examId, Integer.parseInt(sid));
            }
        }

        response.sendRedirect("academics/allocateStudents.jsp");
    }
}

