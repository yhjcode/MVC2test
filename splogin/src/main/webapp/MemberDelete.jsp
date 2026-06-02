<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %><%--jstl 세팅 --%>
    
    <%-- 회원탈퇴 페이지 비밀번호 입력받는 폼 --%>
    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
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

<h2>회원탈퇴</h2>
<h3>비밀번호를 입력하세요</h3>

   <form action="Change.do" method="post"><%--action= 이 요청을 처리할 url주소명시, method= 엑션에 정의된 주소로 데이터를보낼 방식 명시   --%>
       아이디: <input type="text" name="UserId"><br> <%--view input name이 서블릿에 정의된 name과 같아야 한다 --%>
        비밀번호: <input type="password" name="UserPw" id="UserPw" ><br>
         비밀번호 확인: <input type="password" id="UserPwCheck" name="UserPwCheck" onkeyup="checkPassword();">
           <span id="pwMatchMessage"></span><br> <!-- 메시지가 출력될 공간 -->
        <input type="submit" value="확인"> <%-- submit에 의해 로그인버튼을 눌렀을때 input에 입력한 값이 action에 명시된 url로 전송됨 --%>
    </form>



</body>
</html>