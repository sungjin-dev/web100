package com.web100;

import java.io.IOException;

import com.web100.day10.Post;
import com.web100.day10.PostRepository;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class BoardServlet extends HttpServlet{
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        if (request.getServletPath().equals("/board/view")) {
            Post post = null;
            try{
                post = PostRepository.findById(Integer.parseInt(request.getParameter("id")));
            } catch (NumberFormatException e) {
                post = null;
            }
            if (post == null) {
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
                return;
            }
            request.setAttribute("post", post);
            request.getRequestDispatcher("/WEB-INF/views/board/view.jsp").forward(request, response);
            return;
        }
        String q = request.getParameter("q");
        request.setAttribute("post", PostRepository.findAll(q));
        request.getRequestDispatcher("/WEB-INF/views/board/view.jsp").forward(request, response);
    }
}
