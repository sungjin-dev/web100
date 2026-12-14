<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>

<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>도서 목록</title>
</head>
<body>
    <h1>상품 목록</h1>
    <form action="<c:url value='/books'/>" method="get">
        <input name="q" value="${fn:escapeXml(param.q)}"> <button>검색</button>
    </form>
<c:if test="${not empty param.q}">
    <p>검색어 '<c:out value="${param.q}" />'의 결과 ${fn:length(books)}건</p>
</c:if>    
<table>
<tr><th>번호</th><th>제목</th><th>가격</th></tr>
<c:forEach var="b" items="${books}">
<tr>
<td><c:out value="${b.id}" /></td>
<td><a href="${pageContext.request.contextPath}/books/detail?id=${b.id}"><c:out value="${b.title}" /></a></td>
<td><c:out value="${b.price}" /></td>
</tr>
</c:forEach>
</table>
</body>
</html>
