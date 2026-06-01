package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import model.MemberDAO;
import model.MemberDTO;

@WebServlet("/login.do")// 애노테이션으로 폼테그의action 이름과 매핑=내가 바로 login.do 요청을 처리하는 담당자(서블릿)다!" 라고 주소를 매핑함
public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;//직렬화,역직렬화 인증

    // 로그인 폼 화면으로 이동할 때는 GET 방식 요청
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getRequestDispatcher("login.jsp").forward(request, response);
    }// 1. 이동할 목적지 페이지(login.jsp)를 지정하여 요청 전달자(Dispatcher) 객체를 생성합니다.
    // 2. forward를 통해 현재 서블릿이 받은 request와 response 객체를 그대로 유지한 채 login.jsp로 제어권을 넘깁니다. (브라우저 주소창은 바뀌지 않음)
    

    // 로그인 버튼을 눌러 데이터를 제출할 때는 POST 방식 요청
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
     //http패킷의 바디내부에 있는 사용자요청을 utf8로 인코딩   
        
        
        // 1. 사용자가 입력한 값 뽑기
        String id = request.getParameter("UserId");// 이 매개변수가 인풋테그 name과 일치해야 한다
        String pw = request.getParameter("UserPw"); // 입력폼이나 주소창으로부터 받은 요청,데이터를 pw에 저장
        
        // 2. Model(DAO)에 로그인 검증 위임
        MemberDAO dao = new MemberDAO();//dao객체 생성
        MemberDTO user = dao.loginCheck(id, pw);//dao의logincheck메서드의 리턴값(dto객체)를 user에 참조시킴
        
        if(user != null) { // user에 dto객체가 참조되었다면
            // 로그인 상태를 유지하기 위해 세션(Session) 가방에 회원 정보 저장
        	
        	if(user.getLoginNum()==1) {
  
        		  HttpSession session = request.getSession();//requset마다 고유번호가 있는데 이 고유번호의 request에 세션을 할당함(톰켓서버와 request를 보낸 사용자 웹르라우저간의)
                  session.setAttribute("loginUser", user);//그 세션 내부의 key값을 loginuser로 설정하고 기억(로그인 세션을 유지하기위함)
                  // 메인 페이지로 이동 (URL이 바뀌도록 Redirect)
                  response.sendRedirect("main.jsp");// response라는 스트림에 담긴 login.jsp가 처리한 화면결과를 "main.jsp"로 전송?
 
        	}else if(user.getLoginNum()== 0){// 아이디는 맞는데 비번이 틀릴때
              		request.setAttribute("errorMsg", "아이디 또는 비밀번호가 틀렸습니다.");//에러메세지를 설정하고 request에 저장
                    request.getRequestDispatcher("login.jsp").forward(request, response);//제어권을 login.jsp로 이동시키고 애러메시지도 같이 보냄
              		System.out.println("비밀번호가 일치하지 않습니다");
              		
            	}else if(user.getLoginNum()== -1) { // 로그인 실패. user== null인 경우
            		
                		request.setAttribute("errorMsg", "아이디 또는 비밀번호가 틀렸습니다.");//에러메세지를 설정하고 request에 저장
                        request.getRequestDispatcher("login.jsp").forward(request, response);//제어권을 login.jsp로 이동시키고 애러메시지도 같이 보냄
                        System.out.println("아이디가 일치하지 않습니다");
                	}else {
                		 // 그 외의 오류 ()
//                      request.setAttribute("errorMsg", "아이디 또는 비밀번호가 틀렸습니다.");//에러메세지를 설정하고 request에 저장
//                      request.getRequestDispatcher("login.jsp").forward(request, response);//제어권을 login.jsp로 이동시키고 애러메시지도 같이 보냄
                	}


                

        	
        	
          
        } 
    }
}
