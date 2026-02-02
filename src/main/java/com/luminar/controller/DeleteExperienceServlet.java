package com.luminar.controller;

import java.io.IOException;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.luminar.dao.StudentExperienceDAO;

@WebServlet("/deleteExperience")
public class DeleteExperienceServlet extends HttpServlet {


	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        int expId = Integer.parseInt(request.getParameter("id"));
        int studentId = Integer.parseInt(request.getParameter("studentId"));

        new StudentExperienceDAO().deleteExperience(expId);

        response.sendRedirect("academics/editStudent.jsp?id=" + studentId);
    }
}

