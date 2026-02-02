package com.luminar.controller;

import java.io.IOException;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.luminar.dao.DepartmentDAO;

@WebServlet("/addDepartment")
public class AddDepartmentServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        String deptName = request.getParameter("deptName");
        new DepartmentDAO().addDepartment(deptName);
        response.sendRedirect("admin/department.jsp");
    }
}

