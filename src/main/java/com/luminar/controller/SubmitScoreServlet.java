package com.luminar.controller;

import java.io.IOException;
import java.util.Enumeration;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.luminar.dao.ScoreEntryDAO;

@WebServlet("/submitScore")
public class SubmitScoreServlet extends HttpServlet {

 
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws IOException {

        int examId = Integer.parseInt(request.getParameter("examId"));
        ScoreEntryDAO dao = new ScoreEntryDAO();

        Enumeration<String> params = request.getParameterNames();

        while (params.hasMoreElements()) {
            String param = params.nextElement();

            if (param.startsWith("score_")) {
                int studentId =
                    Integer.parseInt(param.split("_")[1]);

                int score =
                    Integer.parseInt(request.getParameter(param));

                String comment =
                    request.getParameter("comment_" + studentId);

                int passId = dao.getPassId(score);

                dao.saveScore(examId, studentId, score, passId, comment);
            }
        }

        response.sendRedirect("trainer/assignedExams.jsp");
    }
}

