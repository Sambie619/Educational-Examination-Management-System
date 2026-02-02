package com.luminar.controller;

import java.io.IOException;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.luminar.dao.BatchDAO;

@WebServlet("/updateBatch")
public class UpdateBatchServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        int batchId = Integer.parseInt(request.getParameter("batchId"));
        int courseId = Integer.parseInt(request.getParameter("courseId"));
        String batchName = request.getParameter("batchName");

        new BatchDAO().updateBatch(batchId, courseId, batchName);
        response.sendRedirect("admin/batch.jsp");
    }
}

