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
    <% if (a == null || a.isBlank() || b == null || b.isBlank()) { %>
        <p>입력 오류</p>
        <p>a와 b에 값을 입력해주세요.</p>

    <% } else if (!a.matches("-?[0-9]+")) { %>
        <p>오류 종류 : NumberFormatException</p>
        <p>a와 b에 반드시 숫자를 입력해주세요.</p>

    <% } else if (b == 0) { %>
        <p>오류 종류 : ArithmeticException</p>
        <p>0으로 나눌 수 없습니다.</p>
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

