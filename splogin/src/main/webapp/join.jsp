<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %><%--jstl 세팅 --%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>회원가입</title>

<!-- 자바스크립트 영역 추가 -->
<script>
    function checkPassword() {
        // name이 아닌 id 속성을 통해 입력창의 값을 가져옵니다.
        var pw = document.getElementById("UserPw").value;// 아래form테그에서 입력받은 비번,비번체크에 정해놓은 id를 통해 식별해서  checkPassword()로 사용
        var pwCheck = document.getElementById("UserPwCheck").value;
        var message = document.getElementById("pwMatchMessage");

        if (pwCheck === "") {
            message.innerHTML = "";
            return;
        }

        if (pw === pwCheck) {
            message.innerHTML = "비밀번호가 일치합니다.";
            message.style.color = "green";
        } else {
            message.innerHTML = "비밀번호가 일치하지 않습니다.";
            message.style.color = "red";
        }
    }
</script>


</head>
<body>
 <h2>회원가입(MVC2)</h2>
    
    <!-- 로그인 실패 시 에러 메시지 출력 (JSTL 사용) -->
    <c:if test="${not empty errorMsg}"> <%--이것은 if문으로$가 ture면 p태그를 실행--%>
        <p style="color:red;">${errorMsg}</p><%--에러메시지를 style속성을 적용해서 웹에 출력 --%>
    </c:if>
    
    
    
    <form action="join.do" method="post"><%--action= 이 요청을 처리할 url주소명시, method= 엑션에 정의된 주소로 데이터를보낼 방식 명시   --%>
        아이디: <input type="text" name="UserId"><br> <%--view input name이 서블릿에 정의된 name과 같아야 한다 --%>
        
        <%-- 비번 더블체크기능 --%>
        비밀번호: <input type="password" id="UserPw" name="UserPw" onkeyup="checkPassword();"><br>
          비밀번호 확인: <input type="password" id="UserPwCheck" name="UserPwCheck" onkeyup="checkPassword();">
           <span id="pwMatchMessage"></span><br> <!-- 메시지가 출력될 공간 -->
           
           
        이름: <input type="text" name="UserName"><br>
        Email: <input type="email" name="UserEmail"><br>
        남: <input type="radio" name="Gender" value="남" checked><br>
        여: <input type="radio" name="Gender" value="여"><br><br>
        <input type="submit" value="회원가입"> <%-- submit에 의해 로그인버튼을 눌렀을때 input에 입력한 값이 action에 명시된 url로 전송됨 --%>
    </form>
    
    
    <input type="button" value="로그인" onclick="location.href='${pageContext.request.contextPath}/login.do'">
    
    
</body>
</html>