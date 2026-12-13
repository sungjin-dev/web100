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