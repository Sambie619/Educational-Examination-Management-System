package com.luminar.controller;

import java.io.IOException;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.luminar.dao.PassingCriteriaDAO;

@WebServlet("/addPassingCriteria")
public class AddPassingCriteriaServlet extends HttpServlet {

  
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        int score = Integer.parseInt(request.getParameter("score"));
        String status = request.getParameter("status");

        new PassingCriteriaDAO().addCriteria(score, status);

        response.sendRedirect("academics/passingCriteria.jsp");
    }
}

