package controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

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
     
        
        
        
        
        String id = request.getParameter("UserId");
        String pw1 =request.getParameter("UserPw");// 우선 입력받은 비번, 비번2를 추출해서 문자열변수에 저장
        String pw2 =request.getParameter("UserPwCheck");
        String name = request.getParameter("UserName");
        String email = request.getParameter("UserEmail");
        String gender  = request.getParameter("Gender");
        
     
        // 회원가입폼 입력받은거 공백검사
        
        if(id == null|| id.trim().isEmpty()||pw1==null||pw1.trim().isEmpty()||pw2== null || pw2.trim().isEmpty()||name ==null || name.trim().isEmpty()||
        		email == null || email.trim().isEmpty()|| gender == null|| gender.trim().isEmpty() ) {
        // 입력받은 데이터들중 null이나 빈칸공백이 하나라도 있을경우
        	
        	  System.out.println("[보안 경고] 파라미터 변조 의심: 필수 항목 누락 유입됨.");
              request.setAttribute("errorMsg", "모든 필수 항목을 올바르게 입력해주세요.");
              request.getRequestDispatcher("/join.jsp").forward(request, response);
              return; // 즉시 중단
        }
        

       // 비밀번호 더블체크작업 
       if(!pw1.equals(pw2)) { // 비번1과 비번2가 다를 경우
    	   
    	   System.out.println("[보안 경고] 파라미터 변조 탐지: 비번 불일치 데이터 강제 전송됨. 시도된 ID: " + id);
           
           // 사용자에게는 친절한 안내 메시지 전달
           request.setAttribute("errorMsg", "비밀번호와 비밀번호 확인이 일치하지 않습니다.");
           request.getRequestDispatcher("/join.jsp").forward(request, response);
           return; // 즉시 중단 (DB 근처에도 안 가고 리턴)
    	   
       }

       MemberDAO dao = new MemberDAO();//dao객체 생성
        // 아이디 중복검사 	
        	if(dao.isIdDuplicate(id)) { // boolean 타입으로 매개변수로 받은 id가 db에 있는지 없는지 조회해서 있으면 true, 없으면 fales
        		
        		request.setAttribute("errorMsg", "이미 가입된 아이디입니다.");
                request.getRequestDispatcher("/join.jsp").forward(request, response);
                return; 
        		
        	}
       
       
        	
        
        MemberDTO dto = new MemberDTO();
        
        // 1. 사용자가 입력한 값 뽑기
        dto.setUserId(request.getParameter("UserId"));//Join.jsp의 action속성 이름과 통일시켜야한다
        dto.setUserPw(request.getParameter("UserPw"));
        dto.setUserName(request.getParameter("UserName"));
        dto.setUserEmail(request.getParameter("UserEmail"));
        dto.setGender(request.getParameter("Gender"));
       
       
        
        
       int result = dao.join(dto);
      
        
        if(result>0){// db에행추가를 성공했을때
        	
        	
        	
      	  HttpSession session = request.getSession();//requset마다 고유번호가 있는데 이 고유번호의 request에 세션을 할당함(톰켓서버와 request를 보낸 사용자 웹르라우저간의)
      	 session.setAttribute("successMsg", "회원가입이 성공적으로 완료되었습니다!");
          session.setAttribute("loginUser", dto);//그 세션 내부의 key값을 loginuser로 설정하고 기억(로그인 세션을 유지하기위함)
          // 메인 페이지로 이동 (URL이 바뀌도록 Redirect)
          
          
          
         response.sendRedirect("main.jsp");// response라는 스트림에 담긴 login.jsp가 처리한 화면결과를 "main.jsp"로 전송?


         return;

        }        	
        	
           
         else if(result<=0) { //행추가가 실패햇을때
            // 에러 메시지를 담아서 로그인 폼으로 돌아감 (Forward)
            request.setAttribute("errorMsg", "다시 입력해주세요.");//에러메세지를 설정하고 request에 저장
            request.getRequestDispatcher("join.jsp").forward(request, response);//제어권을 login.jsp로 이동시키고 애러메시지도 같이 보냄
        }
    }
	
}
