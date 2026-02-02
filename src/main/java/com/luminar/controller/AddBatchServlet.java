package com.luminar.controller;

import java.io.IOException;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.luminar.dao.BatchDAO;

@WebServlet("/addBatch")
public class AddBatchServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        int courseId = Integer.parseInt(request.getParameter("courseId"));
        String batchName = request.getParameter("batchName");

        // FORCE FALSE if needed
        boolean isCombined = false;

        new BatchDAO().addBatch(courseId, batchName, isCombined);

        response.sendRedirect("admin/batch.jsp");
    }
}

