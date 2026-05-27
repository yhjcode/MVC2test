<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head><title>메인 페이지</title></head>
<body>
    <!-- 세션에 저장된 loginUser 오브젝트에서 userName을 꺼내 출력 (EL 문법) -->
    <h2>안녕하세요, ${loginUser.userName}님! 로그정상 작동합니다.</h2>
    <p>아이디: ${loginUser.userId}</p>
    
    <a href="login.jsp">로그아웃 (처음으로)</a>
</body>
</html>
