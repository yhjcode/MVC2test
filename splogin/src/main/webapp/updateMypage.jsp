<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %><%--jstl 세팅 --%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<h2>회원정보 수정</h2>

<!-- 수정 완료 시 컨트롤러의 /Change.do 경로로 폼 데이터를 쏩니다 -->
    <form action="updatedIF.do" method="post">
    
        <!--  아이디: 수정하면 안 되므로 readonly를 부여하고, EL 표현식으로 값을 채웁니다. -->
        <p>
            <label>아이디:</label>
            <input type="text" name="UserId" value="${member.userId}" readonly>
        </p>
        
        <!--  비밀번호: 보안을 위해 기존 비번을 보여주지 않고 공백으로 두거나, 새로 입력받습니다. -->
        <p>
            <label>새 비밀번호:</label>
            <input type="password" name="UserPw" required>
        </p>
        
        <p>
            <label>이름:</label>
            <input type="text" name="UserName" value="${member.userName}" required>
        </p>
        
        
        <!--  이메일: 기존 이메일 주소를 value에 넣어 띄워줍니다. -->
        <p>
            <label>이메일:</label>
            <input type="email" name="UserEmail" value="${member.userEmail}" required>
        </p>
        
        <!--  성별: DB에 저장된 값('남' 또는 '여')과 비교하여 일치하는 항목에 checked를 붙입니다. -->
        <p>
            <label>성별:</label>
            <input type="radio" name="UserGender" value="남" ${member.userGender == '남' ? 'checked' : ''}> 남
            <input type="radio" name="UserGender" value="여" ${member.userGender == '여' ? 'checked' : ''}> 여
        </p>
        
        <button type="submit">수정 완료</button>
        <button type="button" onclick="location.href='MyPage.do'">취소</button>
    </form>

</body>
</html>