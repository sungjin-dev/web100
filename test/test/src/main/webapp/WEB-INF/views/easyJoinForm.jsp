<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%
String errMsg = request.getParameter("errMsg");
String userName = request.getParameter("userName");
String userMail = request.getParameter("userMail");
%>


<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>이름 메일 등록</title>
    <style>
        #red { color:red }
    </style>
</head>
<body>
    <% if (errMsg != null && !errMsg.isBlank()) { %>
        <span id="red"><p>에러 발생: <%= errMsg %></p></span>
    <% } %>  
    <form action="${pageContext.request.contextPath}/easy-join || /join/form" method="post">
        <p>이름</p>
        <input type ="text" name="userName" value="<%= userName == null ? "" : userName %>">
        
        <p>메일</p>
        <input type="email" name="userMail" value="<%= userMail == null ? "" : userMail %>">

    
        <p><button type="submit">가입</button></p>
    </form>     
</body>
</html>


