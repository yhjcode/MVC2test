<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %><%--jstl 세팅 --%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>회원가입</title>
</head>
<body>
 <h2>회원가입(MVC2)</h2>
    
    <!-- 로그인 실패 시 에러 메시지 출력 (JSTL 사용) -->
    <c:if test="${not empty errorMsg}"> <%--이것은 if문으로$가 ture면 p태그를 실행--%>
        <p style="color:red;">${errorMsg}</p><%--에러메시지를 style속성을 적용해서 웹에 출력 --%>
    </c:if>
    
    <form action="join.do" method="post"><%--action= 이 요청을 처리할 url주소명시, method= 엑션에 정의된 주소로 데이터를보낼 방식 명시   --%>
        아이디: <input type="text" name="UserId"><br> <%--view input name이 서블릿에 정의된 name과 같아야 한다 --%>
        비밀번호: <input type="password" name="UserPw"><br>
        이름: <input type="text" name="UserName"><br>
        Email: <input type="email" name="UserEmail"><br>
        남: <input type="radio" name="Gender" value="남" checked><br>
        여: <input type="radio" name="Gender" value="여"><br><br>
        <input type="submit" value="회원가입"> <%-- submit에 의해 로그인버튼을 눌렀을때 input에 입력한 값이 action에 명시된 url로 전송됨 --%>
    </form>
</body>
</html>