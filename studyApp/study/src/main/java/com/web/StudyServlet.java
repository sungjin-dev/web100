package com.web;

import java.io.IOException;
import java.util.Set;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns = {"/study/apply", "/study/list"})
public class StudyServlet extends HttpServlet{
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    
        if (request.getServletPath().equals("/study/apply")) {
            request.getRequestDispatcher("/WEB-INF/views/studyForm.jsp").forward(request, response);

        } else if (request.getServletPath().equals("/study/list")) {
           request.setAttribute("applies", store().list());
           request.getRequestDispatcher("/WEB-INF/views/studyList.jsp").forward(request, response);
        }   
            
    }    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        /* 클라이언트(브라우저)가 서버로 보낸 요청 본문(주로 POST 방식 데이터)의 문자 인코딩을 UTF-8로 해석 */
        String userName = request.getParameter("userName");
        String userEmail = request.getParameter("userEmail");
        String userSubject = request.getParameter("userSubject");
        
        userName = (userName == null) ? "" : userName.trim();
        userEmail = (userEmail == null) ? "" : userEmail.trim();
        userSubject = (userSubject == null) ? "" : userSubject.trim();

        String errMsg = "";
        Set<String> subjects = Set.of("Java", "Python", "Web");

        if (userName.isBlank() || !userName.matches("^[가-힣a-zA-Z0-9]{2,10}$")) {
            errMsg = "이름을 입력하세요. (2-10자)";
        } else if (userEmail.isBlank() || !userEmail.contains("@")) {
            errMsg = "이메일을 입력하세요.(@포함)";
        } else if (userSubject.isBlank() || !subjects.contains(userSubject)) {
            errMsg = "과목을 입력하세요. (Java, Python, Web 중에 고르시오)";
        } else if (store().hasEmail(userEmail)){
            errMsg = "이미 사용하고 있는 이메일입니다. 다른 메일을 입력해주세요.";
        }

        request.setAttribute("userName", userName);
        request.setAttribute("userEmail", userEmail);
        request.setAttribute("userSubject", userSubject);

        if (!errMsg.isBlank()) {
            request.setAttribute("errMsg", errMsg);
            request.getRequestDispatcher("/WEB-INF/views/studyForm.jsp").forward(request, response);
            return ;
        }
        
        store().add(userName, userEmail, userSubject);
       
        response.sendRedirect(request.getContextPath() + "/study/list");

    }

    private ApplyStore store() {
        return (ApplyStore) getServletContext().getAttribute("applyStore");
    }
}

// AppListener : new Applicant() 로 객체를 만들어 ServletContext에 저장
//       ↓
// store()     : 그 객체를 꺼내서 반환
//       ↓
// store().메서드()