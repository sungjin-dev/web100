package com.web;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/books")
public class BookListServlet extends HttpServlet{

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        
        String q = request.getParameter("q");
        
        request.setAttribute("books", store().findAll(q));
        request.getRequestDispatcher("/WEB-INF/views/bookList.jsp").forward(request, response);
    }  
    private BookStore store() {
        return (BookStore) getServletContext().getAttribute("bookStore");
    }  
}
