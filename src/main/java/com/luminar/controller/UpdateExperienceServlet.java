package com.luminar.controller;

import java.io.IOException;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.luminar.dao.StudentExperienceDAO;

@WebServlet("/updateExperience")
public class UpdateExperienceServlet extends HttpServlet {


	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        int expId = Integer.parseInt(request.getParameter("expId"));
        int studentId = Integer.parseInt(request.getParameter("studentId"));
        String company = request.getParameter("company");
        String designation = request.getParameter("designation");
        int exp = Integer.parseInt(request.getParameter("exp"));
        String tech = request.getParameter("tech");

        new StudentExperienceDAO()
            .updateExperience(expId, company, designation, exp, tech);

        response.sendRedirect("academics/editStudent.jsp?id=" + studentId);
    }
}

