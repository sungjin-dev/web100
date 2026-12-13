<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!-- 이 JSP에서 c:로 시작하는 태그는 JSTL 기본 태그 라이브러리를 사용 -->

<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>목록</title>
</head>
<body>
<c:choose>
<c:when test="${empty applies}">
<p>목록이 없습니다.</p>
</c:when>
<c:otherwise>
<table>
<tr><th>순번</th><th>이름</th><th>메일</th><th>과목</th></tr>
<c:forEach var="a" items="${applies}">
<tr>
<td><c:out value="${a.id}" /></td>
<td><c:out value="${a.userName}" /></td>
<td><c:out value="${a.userEmail}" /></td>
<td><c:out value="${a.userSubject}" /></td>
</tr>
</c:forEach>
</table>
</c:otherwise>
</c:choose>
</body>
</html>