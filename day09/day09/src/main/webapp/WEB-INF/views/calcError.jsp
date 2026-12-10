<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isErrorPage="true" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>계산 오류</title>
</head>
<body>
    <h1>계산할 수 없습니다.</h1>
    <% if (a || b == "abc") { %>
        <p>오류 종류 : <%= exception.getClass().getSimpleName() %></p>
        <p>a와 b에 숫자를 넣어주세요.</p>
    <% } %>
    <% else if (b == 0) { %>
        <p>오류 종류 : <%= exception.getClass().getSimpleName() %></p>
        <p>b는 0이 아니어야 합니다.</p> 
    <% } %> 
    <% else if (a != null && !a.isBlank() || b != null && !b.isBlank()) { %>
        <p>오류 종류 : <%= exception.getClass().getSimpleName() %></p>
        <p>a, b에 값을 넣어주세요</p>
    <% } %> 
</body>
</html>

<!-- 
<%
if (조건1) {
%>
    HTML 영역
<%
} else if (조건2) {
%>
    HTML 영역
<%
}
%> -->

