<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%! 
    private int pageCount = 0;

    private String triple(String s) {
        return s + s + s;
    }
%>
<%
    pageCount++;
    int localCount = 0;
    localCount++;
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>스크립트 요소</title>
</head>
<body>
    <%-- JSP 주석: 응답에 나가지 않는다 --%>
    <!-- HTML 주석 : 응답에 그대로 나간다-->
    <p>선언부 필드 pageCount= <%= pageCount %></p> <!-- 새로고침하면 올라감 -->
    <p>스트립트릿 지역변수 localCount= <%= localCount %></p>
    <p>선언부 메서드 triple("하") = <%= triple("하") %></p>
</body>
</html>