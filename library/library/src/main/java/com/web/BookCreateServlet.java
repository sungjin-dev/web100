package com.web;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.UUID;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;

@WebServlet("/books/new")
@MultipartConfig(fileSizeThreshold = 1024 * 1024, maxFileSize = 2 * 1024 * 1024, maxRequestSize = 5 * 1024 * 1024)
public class BookCreateServlet extends HttpServlet{

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getRequestDispatcher("/WEB-INF/views/bookForm.jsp").forward(request, response);
    }
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        
        request.setCharacterEncoding("UTF-8");

        Part part;
        String img_title;
        String errMsg = "";

        try {
            img_title = request.getParameter("img_title");
            part = request.getPart("coverImage");
        } catch (IllegalStateException e) {
            response.setStatus(HttpServletResponse.SC_REQUEST_ENTITY_TOO_LARGE);
            errMsg = "파일은 2MB 이하만 올릴 수 있습니다.";
            return ;
        }
        if (part == null || part.getSize() == 0) {
            errMsg = "이미지 파일을 선택하세요.";
            return ;
        }
        String ext = imageExtension(part);
        if (ext == null) {
            errMsg = "PNG 또는 JPG 이미지만 올릴 수 있습니다.";
            return ;
        }

        FileStore store = FileStore.of(getServletContext());
        String saved_fileName = UUID.randomUUID() + ext;
        try (InputStream in = part.getInputStream()) {
            Files.copy(in,  store.dir().resolve(saved_fileName));
        }
        String origin_fileName = part.getSubmittedFileName();
        origin_fileName = origin_fileName.substring(Math.max(origin_fileName.lastIndexOf('/'), origin_fileName.lastIndexOf('\\')) +1);
        store.add(new UploadedFile(saved_fileName, origin_fileName, img_title == null? "" : img_title.trim(), part.getSize()));

        String title = request.getParameter("title");
        String author = request.getParameter("author");
        String publisher = request.getParameter("publisher");
        String price = request.getParameter("price");
        String description = request.getParameter("description");
        String date = request.getParameter("date");
        Path path = store.dir();
        
        title = (title == null) ? "" : title.trim();
        author = (author == null) ? "" : author.trim();
        publisher = (publisher == null) ? "" : publisher.trim();
        price = (price == null) ? "" : price.trim();
        description = (description == null) ? "" : description.trim();
        date = (date == null) ? "" : date.trim();

        if (title.isBlank()) {
            errMsg = "책 제목을 입력해주세요.";
        } else if (author.isBlank()) {
            errMsg = "저자를 입력하세요.";
        } else if (publisher.isBlank()) {
            errMsg = "이메일을 입력하세요.";
        } else if (price.isBlank() || price.matches("^[0-9]$")) {
            errMsg = "숫자를 입력해주세요.";
        } else if (description.isBlank()) {
            errMsg = "설명을 입력하세요.";
        } else if (date.isBlank()) {
            errMsg = "등록일을 입력하세요.";
        } else if (store().hasTitle(title)){
            errMsg = "이미 존재하는 책입니다. 다른 도서를 입력해주세요.";
        }
        
        request.setAttribute("title", title);
        request.setAttribute("author", author);
        request.setAttribute("publisher", publisher);
        request.setAttribute("price", price);
        request.setAttribute("description", description);
        request.setAttribute("date", date);
        request.setAttribute("origin_fileName", origin_fileName);
        request.setAttribute("saved_fileName", saved_fileName);
        request.setAttribute("path", path);

        if (!errMsg.isBlank()) {
            request.setAttribute("errMsg", errMsg);
            request.getRequestDispatcher("/WEB-INF/views/bookForm.jsp").forward(request, response);
            return ;
        }
        
        store().add(title, author, publisher, price, description, date, saved_fileName, origin_fileName);
    
        response.sendRedirect(request.getContextPath() + "/books");
    }

    private BookStore store() {
        return (BookStore) getServletContext().getAttribute("bookStore");
    }

    private String imageExtension(Part part) throws IOException {
        byte[] head = new byte[8];
        int n;
        try (InputStream in = part.getInputStream()) {
            n = in.readNBytes(head, 0, 8);
        }
        if (n >= 8 && head[0] == (byte) 0x89 && head[1] == 'P' && head[2] == 'N' && head[3] == 'G') {
            return ".png";
        }
        if (n >= 3 && head[0] == (byte) 0xFF && head[1] == (byte) 0xD8 && head[2] == (byte) 0xFF) {
            return ".jpg";
        }
        return null;
    }
}

