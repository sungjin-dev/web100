<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>

<%
    String errMsg = (String) request.getAttribute("errMsg");
    String title = (String) request.getAttribute("title");
    String author = (String) request.getAttribute("author");
    String publisher = (String) request.getAttribute("publisher");
    String price = (String) request.getAttribute("price");
    String description = (String) request.getAttribute("description");
    String date = (String) request.getAttribute("date");
%>

<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>가입</title>
</head>
<body>
    <c:if test="${not empty errMsg}">
        <p style="color:red"><c:out value="${errMsg}"/></p>
    </c:if>
    
    <h2>내용 입력하기</h2>
    <form action="${pageContext.request.contextPath}/books/new" method="post" enctype="multipart/form-data">
        <p>제목 : <input type="text" name="title" value="<c:out value='${title}'/>"></p>
        
        <p>저자 : <input type="text" name="author" value="<c:out value='${author}'/>"></p>
        
        <p>출판사 : <input type="text" name="publisher" value="<c:out value='${publisher}'/>"></p>
        
        <p>가격 : <input type="text" name="price" value="<c:out value='${price}'/>"></p>
        
        <p>설명 : <input type="text" name="description" value="<c:out value='${description}'/>"></p>
        
        <p>등록일 : <input type="text" name="date" value="<c:out value='${date}'/>"></p>
        
        <p>파일 (PNG · JPG, 2MB 이하) <input type="file" name="coverImage" accept="image/*"> </p>
        <p><button type="submit">올리기</button></p>
</body>
</html>
