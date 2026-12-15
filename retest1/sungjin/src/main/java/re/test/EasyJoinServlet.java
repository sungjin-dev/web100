package re.test;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns = {"/reeasy-join", "/join/reform"})
public class EasyJoinServlet extends HttpServlet{
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getRequestDispatcher("/WEB-INF/views/easyJoinForm.jsp").forward(request, response);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        String userName = request.getParameter("userName");
        String userEmail = request.getParameter("userEmail");

        userName = (userName == null) ? "" : userName.trim();
        userEmail = (userEmail == null) ? "" : userEmail.trim();

        String errMsg = "";

        if (userName.isBlank()) {
            errMsg = "이름을 입력하세요.";
        } else if (userEmail.isBlank() || !userEmail.contains("@")) {
            errMsg = "올바른 이메일을 입력하세요.";
        }

        request.setAttribute("userName", userName);
        request.setAttribute("userEmail", userEmail);

        if (!errMsg.isBlank()) {
            request.setAttribute("errMsg", errMsg);
            request.getRequestDispatcher("/WEB-INF/views/easyJoinForm.jsp").forward(request, response);
            return ;
        }

        request.getRequestDispatcher("/WEB-INF/views/easyJoinResult.jsp").forward(request, response);
    }                                        
}

