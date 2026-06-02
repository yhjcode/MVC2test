<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %><%--jstl 세팅 --%>
    
    <%-- 마이페이지 화면(회원탈퇴, 회원정보수정 버츤, 폼 포함) --%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<input type="button" value="회원탈퇴" onclick="location.href='${pageContext.request.contextPath}/delete.do'">

<input type="button" value="회원정보수정" onclick="location.href='${pageContext.request.contextPath}/Change.do'">


</body>
</html>