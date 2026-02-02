package com.luminar.controller;

import com.luminar.dao.LoginDAO;
import com.luminar.dao.StaffDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.ResultSet;

@WebServlet("/signup")
public class SignupServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int deptId = Integer.parseInt(request.getParameter("deptId"));
        String rollNo = request.getParameter("rollNo");
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        StaffDAO staffDAO = new StaffDAO();
        LoginDAO loginDAO = new LoginDAO();

        try {
            ResultSet rs = staffDAO.getStaffByRollAndDept(rollNo, deptId);

            if (!rs.next()) {
                response.getWriter().println("Invalid staff details");
                return;
            }

            int staffId = rs.getInt("staff_id");

            if (loginDAO.isAlreadyRegistered(staffId)) {
                response.getWriter().println("Already registered. Please login.");
                return;
            }

            String role =
                    deptId == 2 ? "ACADEMICS" :
                    deptId == 3 ? "TRAINER" :
                    "HR";

            boolean inserted =
                    loginDAO.insertLogin(staffId, username, password, role);

            if (inserted) {
                response.sendRedirect("login.jsp");
            } else {
                response.getWriter().println("Signup failed");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

