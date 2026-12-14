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
    
    <form action="${pageContext.request.contextPath}/books/new" method="post">
        <p>제목</p>
        <input type="text" name="title" value="<c:out value='${title}'/>">
        <p>저자</p>
        <input type="text" name="author" value="<c:out value='${author}'/>">
        <p>출판사</p>
        <input type="text" name="publisher" value="<c:out value='${publisher}'/>">
        <p>가격</p>
        <input type="text" name="price" value="<c:out value='${price}'/>">
        <p>설명</p>
        <input type="text" name="description" value="<c:out value='${description}'/>">
        <p>등록일</p>
        <input type="text" name="date" value="<c:out value='${date}'/>">

        <a href="${pageContext.request.contextPath}/books/new-cover">Upload</a>
       

        <p><button type="submit">가입</button></p>
    </form>    
</body>
</html>

  <h1>이미지 올리기</h1><p class=\"msg\">" + Html.escape(msg) + "</p>");
<form action=\"upload\" method=\"post\" enctype=\"multipart/form-data\">");
"<p>제목 <input name=\"title\"></p>");
 <p>파일 <input type=\"file\" name=\"image\" accept=\"image/png,image/jpeg\"> (PNG · JPG, 2MB 이
하)</p>");
out.println("<p><button type=\"submit\">올리기</button></p></form>");
out.println("<p><a href=\"files\">올린 이미지 보기</a></p></body></html>");