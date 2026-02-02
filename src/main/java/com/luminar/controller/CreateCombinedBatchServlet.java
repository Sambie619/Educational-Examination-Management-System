package com.luminar.controller;

import java.io.IOException;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.luminar.dao.BatchDAO;

@WebServlet("/createCombinedBatch")
public class CreateCombinedBatchServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        int courseId = Integer.parseInt(request.getParameter("courseId"));
        String batchName = request.getParameter("batchName");
        String[] batchIds = request.getParameterValues("batchIds");

        BatchDAO dao = new BatchDAO();

        int combinedBatchId =
            dao.insertCombinedBatch(courseId, batchName);

        for (String bid : batchIds) {
            dao.insertBatchMapping(combinedBatchId, Integer.parseInt(bid));
        }

        response.sendRedirect("academics/home.jsp");
    }
}

