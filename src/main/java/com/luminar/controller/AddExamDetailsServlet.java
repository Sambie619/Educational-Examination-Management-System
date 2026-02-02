package com.luminar.controller;

import java.io.IOException;
import java.sql.Date;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.luminar.dao.ExamDetailsDAO;

@WebServlet("/addExamDetails")
public class AddExamDetailsServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws IOException {

        int examModeId = Integer.parseInt(request.getParameter("examModeId"));
        int batchId = Integer.parseInt(request.getParameter("batchId"));
        String examName = request.getParameter("examName");
        Date examDate = Date.valueOf(request.getParameter("examDate"));

        new ExamDetailsDAO()
            .addExam(examModeId, batchId, examName, examDate);

        response.sendRedirect("academics/examDetails.jsp");
    }
}

