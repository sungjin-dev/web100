package com.web;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/books/image")
public class BookImageServlet extends HttpServlet{
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String name = request.getParameter("name");
        FileStore store = FileStore.of(getServletContext());
        UploadedFile f = name == null || !name.matches("[0-9a-f\\-]{36}\\.(png|jpg)") ? null : store.find(name);
        if (f == null) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
            return ;
        }
        response.setContentType(name.endsWith(".png") ? "image/png" : "image/jpeg");
        
        Path path = store.dir().resolve(f.getSaved_fileName());

        if (!Files.isRegularFile(path)) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        response.setContentType(name.endsWith(".png")
                ? "image/png" : "image/jpeg");

        response.setContentLengthLong(Files.size(path));

        Files.copy(path, response.getOutputStream());
    }
}



  

    
