<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>

<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>도서 세부 설명</title>
</head>
<body>
    <h1>도서 세부 설명</h1>

<img src="${pageContext.request.contextPath}/books/image?name=${book.saved_fileName}">">

<table>
<tr><th>번호</th><th>제목</th><th>저자</th><th>출판사</th><th>가격</th><th>설명</th><th>등록일</th></tr>
<tr>
<td><c:out value="${book.id}" /></a></td>
<td><c:out value="${book.title}" /></td>
<td><c:out value="${book.author}" /></td>
<td><c:out value="${book.publisher}" /></td>
<td><c:out value="${book.price}" /></td>
<td><c:out value="${book.description}" /></td>
<td><c:out value="${book.date}" /></td>
</tr>
</table>
</body>
</html>