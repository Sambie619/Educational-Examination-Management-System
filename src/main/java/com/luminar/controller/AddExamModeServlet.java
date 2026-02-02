package com.luminar.controller;

import java.io.IOException;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.luminar.dao.ExamModeDAO;

@WebServlet("/addExamMode")
public class AddExamModeServlet extends HttpServlet {


	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        int deptId = Integer.parseInt(request.getParameter("deptId"));
        String examMode = request.getParameter("examMode");

        new ExamModeDAO().addExamMode(deptId, examMode);

        response.sendRedirect("academics/examMode.jsp");
    }
}
