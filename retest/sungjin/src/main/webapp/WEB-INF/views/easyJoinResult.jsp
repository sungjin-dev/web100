<%@ page contentType="text/html"; charset=UTF-8" pageEncoding="UTF-8" %>
<% 
    String userName = (String) request.getAttribute("userName");
    String userEmail = (String) request.getAttribute("userEmail");
%>

<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>가입 완료 축하</title>
</head>
<body>
    <p><%= userName == null ? "" : userName %> 님 환영합니다. </p>
    <p>메일 주소 : <%= userEmail == null ? "" : userEmail %> 님 환영합니다. </p>
</body>
</html>