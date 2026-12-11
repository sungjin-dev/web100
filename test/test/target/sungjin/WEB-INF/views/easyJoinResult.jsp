<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html lang="ko">
<head><meta charset="UTF-8"><title>가입 완료 안내</title></head>
<body>
    <% if (userName == null || userEmail == null) { %>
        <p>가입 오류입니다.</p>
    <% } %>
    <% else { %>
        <p><% userName %> 님 환영합니다. </p> 
        <p>메일 주소 : <%= userEmail %>.</p>
</body>
</html>