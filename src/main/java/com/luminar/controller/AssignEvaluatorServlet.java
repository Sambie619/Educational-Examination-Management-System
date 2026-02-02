package com.luminar.controller;

import java.io.IOException;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.luminar.dao.ExamEvaluationAllotmentDAO;

@WebServlet("/assignEvaluator")
public class AssignEvaluatorServlet extends HttpServlet {

   
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws IOException {

        int examId = Integer.parseInt(request.getParameter("examId"));
        int trainerId = Integer.parseInt(request.getParameter("trainerId"));

        new ExamEvaluationAllotmentDAO()
            .assignEvaluator(examId, trainerId);

        response.sendRedirect("academics/evaluationAllotment.jsp");
    }
}

