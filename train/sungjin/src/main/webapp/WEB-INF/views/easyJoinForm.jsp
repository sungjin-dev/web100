<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%
    String errMsg = (String) request.getAttribute("errMsg");
    String userName = (String) request.getAttribute("userName");
    String userEmail = (String) request.getAttribute("userEmail");
%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>이름 메일 등록</title>
</head>
<body>
    <% if (errMsg !=null && !errMsg.isBlank()) { %> 
        <p style="color:red"><%= errMsg %></p>
    <% } %>

    <form action="{pageContext.request.contextPath}/easy-join" method="post">
        <p>이름</p>
        <input name="userName" value="<%= userName == null ? "" : userName %>"
        <p>메일</p>
        <input name="userEmail" value="<%= userEmail == null ? "" : userName %>"
        <p><button type="submit">가입</button></p>
    </form>
</body>
</html>

<!-- pageContext.request.contextPath는 웹에서 상대적인 경로

pageContext 객체는 javax.servlet.jsp.PageContext 클래스를 상속해 웹 컨테이너가 JSP 실행시 자동으로 생성해서 제공하는 내장 객체이다. -->

<!-- contextPath는 현재 실행 중인 웹 애플리케이션의 경로 -->