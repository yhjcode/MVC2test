<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %><%--jstl 세팅 --%>
<!DOCTYPE html>
<html>
<head><title>메인 페이지</title></head>
<body>



<!-- 로그인 실패 시 에러 메시지 출력 (JSTL 사용) -->
    <c:if test="${not empty successMsg}"> <%--이것은 if문으로$가 ture면 p태그를 실행--%>
        <p style="color:blue;">${successMsg}</p>
        <c:remove var="successMsg" scope="session" />
    </c:if>

    <!-- 세션에 저장된 loginUser 오브젝트에서 userName을 꺼내 출력 (EL 문법) -->
    <h2>안녕하세요, ${loginUser.userName}님! 회원가입 완료했습니다.</h2>
    <p>아이디: ${loginUser.userId}</p>
    
    
    
    <input type="button" value="마이페이지" onclick="location.href='${pageContext.request.contextPath}/MyPage.do'"><br>
    
    
    <a href="login.jsp">로그아웃 (처음으로)</a>
</body>
</html>
