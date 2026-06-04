<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%> <%--자바코드사용선언,자바인코딩utf8선언 --%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %><%--jstl 세팅 --%>
<!DOCTYPE html>
<html>
<head><title>로그인</title></head>
<body>

    <h2>로그인</h2>
    
    <!-- 로그인 실패 시 에러 메시지 출력 (JSTL 사용) -->
    <c:if test="${not empty errorMsg}"> <%--이것은 if문으로$가 ture면 p태그를 실행--%>
        <p style="color:red;">${errorMsg}</p><%--에러메시지를 style속성을 적용해서 웹에 출력 --%>
    </c:if>
    
    
    
    <!--  회원탈퇴후 JSTL을 이용해 메시지가 있을 때만 alert 창 띄우기 -->
<c:if test="${not empty sessionScope.msg}">
    <script>
        alert("${sessionScope.msg}");
    </script>
    <!-- 알림창을 한 번 띄운 후에는 세션에서 메시지를 지워줍니다 (새로고침 시 또 뜨는 것 방지) -->
    <c:remove var="msg" scope="session" />
</c:if>
    
    
    <form action="login.do" method="post"><%--action= 이 요청을 처리할 url주소명시, method= 엑션에 정의된 주소로 데이터를보낼 방식 명시   --%>
        아이디: <input type="text" name="UserId"><br> <%--view input name이 서블릿에 정의된 name과 같아야 한다 --%>
        비밀번호: <input type="password" name="UserPw"><br>
        <input type="submit" value="로그인"> <%-- submit에 의해 로그인버튼을 눌렀을때 input에 입력한 값이 action에 명시된 url로 전송됨 --%>
    </form>
    
    <input type="button" value="회원가입" onclick="location.href='${pageContext.request.contextPath}/joinForm.do'">
   
    
                                                                                                
    
    
    
</body>
</html>
