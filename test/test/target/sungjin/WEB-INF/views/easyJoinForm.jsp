<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%
String errMsg = (String) request.getAttribute("errMsg");
String userName = (String) request.getAttribute("userName");
String userEmail = (String) request.getAttribute("userEmail");
%>


<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>이름 메일 등록</title>
</head>
<body>
    <% if (errMsg != null && !errMsg.isBlank()) { %>
        <p style="color:red"><%= errMsg %></p>
    <% } %> 
    <form action="${pageContext.request.contextPath}/easy-join" method="post">  <!-- body에 담김 -->
                    <!-- request.getContextPath() 와 같음 -->
                   <!--/sungjin / easy-join
                      └─ 앱 ──┘ └─서블릿 URL┘ -->
        <p>이름</p>
        <input name="userName" value="<%= userName == null ? "" : userName %>">
        
        <p>메일</p>
        <input name="userEmail" value="<%= userEmail == null ? "" : userEmail %>">
            <!-- 단, 입력란이 type="email"이면 @가 없을 때 브라우저가 먼저 막아서 서버로 전송되지 않는다.
                 단, type="email"은 형식만 확인해서 빈칸은 통과합니다. 빈칸까지 막으려면 required를 붙인다. -->
        <p><button type="submit">가입</button></p>
    </form>     
</body>
</html>


<!-- 개발자 도구(F12): type="email"을 type="text"로 바꾸고 abc를 전송
직접 요청: 브라우저 화면 없이 POST 전송 -->