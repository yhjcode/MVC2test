package controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.MemberDAO;
import model.MemberDTO;

//호원탈퇴,회원정보 컨트롤러     마이패이지, 회원탈퇴,회원정보수정페이지와 매핑 후 doget에서처리
// 회원 탈퇴 메서드를 호출후 리턴값을 받아서 회원탈퇴처리


	

	@WebServlet({"/MyPage.do","/delete.do","/Change.do"})
	
	public class MemberServlet  extends HttpServlet {

		
		private static final long serialVersionUID = 1L;//직렬화,역직렬화 인증


	    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	       
	        
	        
	        
	        
	        String uri =request.getRequestURI(); // get방싣으로 들어온 url정보를 문자열로저장
	        
	        if (uri.endsWith("/MyPage.do")) {
	        	
	        	request.getRequestDispatcher("MyPage.jsp").forward(request, response);
	        	
	       
	        }else if(uri.endsWith("delete.do")) {
	        	
	        	request.getRequestDispatcher("MemberDelete.jsp").forward(request, response);
	        	
	        }
	        
	        
	        
	    }
	   

	 
	    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	        request.setCharacterEncoding("UTF-8");
	     
	        
	        
	        
	        
	        String id = request.getParameter("UserId");
	        String pw1 =request.getParameter("UserPw");// 우선 입력받은 비번, 비번2를 추출해서 문자열변수에 저장
	        String pw2 =request.getParameter("UserPwCheck");
	      
	     
	        // 회원가입폼 입력받은거 공백검사
	        
	        if(id == null|| id.trim().isEmpty()||pw1==null||pw1.trim().isEmpty()||pw2== null || pw2.trim().isEmpty() ) {
	        // 입력받은 데이터들중 null이나 빈칸공백이 하나라도 있을경우
	        	
	        	  System.out.println("[보안 경고] 파라미터 변조 의심: 필수 항목 누락 유입됨. 시도된 ID: " +id);
	              request.setAttribute("errorMsg", "모든 필수 항목을 올바르게 입력해주세요.");
	              request.getRequestDispatcher("/MemberDelete.jsp").forward(request, response);
	              return; // 즉시 중단
	        }
	        

	       // 비밀번호 더블체크작업 
	       if(!pw1.equals(pw2)) { // 비번1과 비번2가 다를 경우
	    	   
	    	   System.out.println("[보안 경고] 파라미터 변조 탐지: 비번 불일치 데이터 강제 전송됨.");
	           
	           // 사용자에게는 친절한 안내 메시지 전달
	           request.setAttribute("errorMsg", "비밀번호와 비밀번호 확인이 일치하지 않습니다.");
	           request.getRequestDispatcher("/join.jsp").forward(request, response);
	           return; // 즉시 중단 (DB 근처에도 안 가고 리턴)
	    	   
	       }

	       MemberDAO dao = new MemberDAO();//dao객체 생성
	      
	       
	       
	        	
	        
//	        MemberDTO dto = new MemberDTO();
//	        
//	        // 1. 사용자가 입력한 값 뽑기
//	        dto.setUserId(request.getParameter("UserId"));//Join.jsp의 action속성 이름과 통일시켜야한다
//	        dto.setUserPw(request.getParameter("UserPw"));
//	       
//	       
	        
	        
	       int result = dao.DeleteMemer(id, pw1);
	        
	        if(result>0){// db에행추가를 성공했을때
	        	
	        	request.setAttribute("successMsg", "회원탈퇴 완료.");
	        	
	        	request.getRequestDispatcher("main.jsp").forward(request, response);
	        	
	        	

	        }        	
	        	
	           
	         else if(result<=0) { //행추가가 실패햇을때
	            // 에러 메시지를 담아서 로그인 폼으로 돌아감 (Forward)
	            request.setAttribute("errorMsg", "아이디 또는 비밀번호가 틀렸습니다.");//에러메세지를 설정하고 request에 저장
	            request.getRequestDispatcher("join.jsp").forward(request, response);//제어권을 login.jsp로 이동시키고 애러메시지도 같이 보냄
	        }
	    }
	
	
	
	
}
