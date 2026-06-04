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


  <!-- 회원탈퇴 실패 시 에러 메시지 출력 (JSTL 사용) -->
    <c:if test="${not empty errorMsg}"> <%--이것은 if문으로$가 ture면 p태그를 실행--%>
        <p style="color:red;">${errorMsg}</p><%--에러메시지를 style속성을 적용해서 웹에 출력 --%>
    </c:if>



<!-- 실무 기준 놓치기 쉬운 체크리스트 (피드백)현재 구상하신 로직에서 실무 환경을 고려할 때 보완해야 할 점들입니다.
아이디 입력받지 않기 (보안)탈퇴 폼(deleteForm.jsp)에서 아이디와 비번을 모두 입력받게 하면, 악의적인 사용자가 다른 사람의 아이디와 비번을 무차별 대입해 탈퇴시킬 위험이 있습니다.
아이디는 현재 로그인된 세션(session.getAttribute("loginId"))에서 컨트롤러가 직접 꺼내 써야 합니다. 탈퇴 폼에서는 오직 비밀번호만 입력받으세요.
진짜 데이터를 삭제할 것인가? (Soft Delete vs Hard Delete)실무에서는 DELETE 쿼리로 회원 테이블의 행을 즉시 지우는 일(Hard Delete)이 드뭅니다. 
사용자가 탈퇴 후 "실수로 탈퇴했다 복구해달라"고 하거나, 탈퇴한 회원이 작성한 게시글 데이터가 붕괴하기 때문입니다.
실무 방식: 회원 테이블에 status(상태: 정상/탈퇴), del_date(탈퇴일) 컬럼을 두고, 탈퇴 시 UPDATE member SET status = 'D', del_date = SYSDATE WHERE id = ?로 처리합니다. 
로그인할 때는 status = 'A'(정상)인 회원만 로그인되게 막습니다. (현재 공부 단계라면 DELETE로 먼저 성공하신 후, 나중에 UPDATE 방식으로 고쳐보세요!)
참조 무결성 제약조건 (Foreign Key) 오류만약 나중에 회원이 글을 쓰는 '게시판 기능'을 추가하게 되면, 회원 테이블의 데이터를 DELETE할 때 오류(외래키 무결성 제약조건 위배)가 발생하여
 서버가 터질 수 있습니다. 위의 UPDATE 방식을 쓰는 이유이기도 합니다.
 -->>






   <form action="Change.do" method="post"><%--action= 이 요청을 처리할 url주소명시, method= 엑션에 정의된 주소로 데이터를보낼 방식 명시   --%>
       아이디: <input type="text" name="UserId"><br> <%--view input name이 서블릿에 정의된 name과 같아야 한다 --%>
        비밀번호: <input type="password" name="UserPw" id="UserPw" ><br>
         비밀번호 확인: <input type="password" id="UserPwCheck" name="UserPwCheck" onkeyup="checkPassword();">
           <span id="pwMatchMessage"></span><br> <!-- 메시지가 출력될 공간 -->
        <input type="submit" value="확인"> <%-- submit에 의해 로그인버튼을 눌렀을때 input에 입력한 값이 action에 명시된 url로 전송됨 --%>
    </form>



</body>
</html>