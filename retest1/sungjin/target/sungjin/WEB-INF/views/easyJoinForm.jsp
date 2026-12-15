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
    <title>가입 양식</title>
</head>
<body>
    <% if (errMsg !=null && !errMsg.isBlank()) { %>
        <p style="color:red"><%= errMsg %></p>
    <% } %>

    <form action="${pageContext.request.contextPath}/reeasy-join" method="post">
        <p>이름 :  <input type="text" name="userName" value="<%= userName == null ? "" : userName %>">  </p>

        <p>메일 :  <input name="userEmail" value="<%= userEmail == null ? "" : userEmail %>">  </p>
        <p> <button type="submit">제출</button> </p>
    </form>
</body>
</html>