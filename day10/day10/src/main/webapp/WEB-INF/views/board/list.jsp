<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>

<jsp:include page="/WEB-INF/views/layout/header.jsp">
    <jsp:param name="title" value="게시글 보기" />
</jsp:include>
<h1>게시글 목록</h1>
<form action="<c:url value='/board/list' />" method="get">
    <input name="q" value="${fn:escapeXml(param.q)}"> <button>검색</button>
</form>
<c:if test="${not empth param.q}">
    <p>검색어 '<c:out value="${param.q}" />'의 결과 ${fn:length(posts)}건</p>
</c:if>
<c:choose>
    <c:when test="${empth posts}">
        <p>게시글이 없습니다.</p>
    </c:when>
    <c:otherwise>
        <table>
            <tr>
                <th>순번</th>
                <th>번호</th>
                <th>제목</th>
                <th>작성자</th>
                <th>조회</th>
                <th>작성일</th>
            </tr>
            <c:forEach var="p" items="{posts}" varStatus="s">
                <tr>
                    <td>${s.count}</td>
                    <td>${p.id}</td>
                    <td>
                        <c:if test="${p.notice}"><span class="notice">[공지]</span></c:if>
                        <c:url var="viewUrl" value="/board/view"><c:param name="id" value="${p.id}" /></c:url> 
                        <a href="$"
                    </td>
                </tr>
            </c:forEach>
        </table>
    </c:otherwise>
</c:choose>