<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>

<%
    String errMsg = (String) request.getAttribute("errMsg");
    String userName = (String) request.getAttribute("userName");
    String userEmail = (String) request.getAttribute("userEmail");
    String userSubject = (String) request.getAttribute("userSubject");
%>

<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>가입</title>
</head>
<body>
    <c:if test="${not empty errMsg}"> <!-- 기존의 errMsg != null && !errMsg.isBlank()를 대신 -->
        <p style="color:red"><c:out value="${errMsg}"/></p>
    </c:if>
    
    <form action="${pageContext.request.contextPath}/study/apply" method="post">
        <p>이름</p>
        <input type="text" name="userName" value="<c:out value='${userName}'/>">

        <p>메일</p>
        <input type="text" name="userEmail" value="<c:out value='${userEmail}'/>">

        <p>과목</p>
        <select type="text" name="userSubject">  <!-- select에는 value 안 먹힘 -->
            <option value="">선택하세요</option>
            <option value="Python" ${userSubject == 'Python' ? 'selected' : ''}>파이썬</option>
            <option value="Java" ${userSubject == 'Java' ? 'selected' : ''}>자바</option>
            <option value="Web" ${userSubject == 'Web' ? 'selected' : ''}>웹</option>
           
        </select>    

        <p><button type="submit">가입</button></p>
    </form>    
</body>
</html>