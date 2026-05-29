package controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.MemberDAO;
import model.MemberDTO;

@WebServlet({"/join.do","/joinForm.do"})
public class JoinServlet extends HttpServlet {

	
	private static final long serialVersionUID = 1L;//직렬화,역직렬화 인증


    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        //request.getRequestDispatcher("login.jsp").forward(request, response);
        
        
        
        
        String uri =request.getRequestURI(); // get방싣으로 들어온 url정보를 문자열로저장
        
        if (uri.endsWith("/joinForm.do")) {
        	
        	request.getRequestDispatcher("join.jsp").forward(request, response);
        	
        }else {}
        
        
        
    }
   

 
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
     
        
        
        
        
        
        MemberDTO dto = new MemberDTO();
        
        // 1. 사용자가 입력한 값 뽑기
        dto.setUserId(request.getParameter("UserId"));//Join.jsp의 action속성 이름과 통일시켜야한다
        dto.setUserPw(request.getParameter("UserPw"));
        dto.setUserName(request.getParameter("UserName"));
        dto.setUserEmail(request.getParameter("UserEmail"));
        dto.setGender(request.getParameter("Gender"));
       
       
        
        MemberDAO dao = new MemberDAO();//dao객체 생성
       int result = dao.join(dto);
        
        if(result>0){// db에행추가를 성공했을때
        	
        	request.setAttribute("successMsg", "회원가입 성공.");
        	
        	request.getRequestDispatcher("main.jsp").forward(request, response);
        	
        	

        }        	
        	
           
         else if(result<=0) { //행추가가 실패햇을때
            // 에러 메시지를 담아서 로그인 폼으로 돌아감 (Forward)
            request.setAttribute("errorMsg", "아이디 또는 비밀번호가 틀렸습니다.");//에러메세지를 설정하고 request에 저장
            request.getRequestDispatcher("join.jsp").forward(request, response);//제어권을 login.jsp로 이동시키고 애러메시지도 같이 보냄
        }
    }
	
}
