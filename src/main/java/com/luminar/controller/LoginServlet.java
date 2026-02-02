package com.luminar.controller;

import com.luminar.dao.LoginDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.ResultSet;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        LoginDAO loginDAO = new LoginDAO();

        try {
            ResultSet rs = loginDAO.validateLogin(username, password);

            if (!rs.next()) {
                response.getWriter().println("Invalid username or password");
                return;
            }

            String role = rs.getString("login_role");
            int staffId = rs.getInt("staff_id");

            // session
            HttpSession session = request.getSession();
            session.setAttribute("staffId", staffId);
            session.setAttribute("role", role);
            session.setAttribute("username", username);

            // role-based redirect
            switch (role) {
                case "ADMIN":
                    response.sendRedirect("admin/home.jsp");
                    break;
                case "ACADEMICS":
                    response.sendRedirect("academics/home.jsp");
                    break;
                case "TRAINER":
                    response.sendRedirect("trainer/home.jsp");
                    break;
                case "HR":
                    response.sendRedirect("hr/home.jsp");
                    break;
                default:
                    response.getWriter().println("Unknown role");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
