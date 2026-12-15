package com.web;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/books/detail")
public class BookDetailServlet extends HttpServlet{
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    
        Book book = null;
        try {
            book = store().findById(Integer.parseInt(request.getParameter("id")));
        } catch (NumberFormatException e) {
            book = null;
        }
        if (book == null) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }
        request.setAttribute("book", book);
        request.getRequestDispatcher("/WEB-INF/views/bookDetail.jsp").forward(request, response);
        return;
    } 
    private BookStore store() {
        return (BookStore) getServletContext().getAttribute("bookStore");
    }  
}
        
