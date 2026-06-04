package controller;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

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
	        	
	        	  System.out.println("[보안 경고] 파라미터 변조 의심: 필수 항목 누락 유입됨. 시도된 ID: " + id);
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
	      
	       
	       
	        	

	        
	       int result = dao.DeleteMemer(id, pw1);
	        
	        if(result>0){// 튜플삭제 성공시
	        	
	        	
	        	 HttpSession session = request.getSession();
	        	    
	        	    // 2. 알림창에 띄울 메시지를 세션에 임시 저장 (리다이렉트 후에도 유지되도록)
	        	    session.setAttribute("msg", "회원탈퇴가 완료되었습니다. 그동안 이용해주셔서 감사합니다.");
	        	    
	        	    // 3. 기존 세션의 로그인 정보만 먼저 제거 (또는 세션을 새로 고침)
	        	    session.removeAttribute("loginUser"); 
	        	    
	        	    // 4. 로그인 폼으로 주소 이동 (리다이렉트)
	        	    response.sendRedirect("login.jsp");

	        }        	
	        	
	        
	        
	        
	        /*
	         * forward를 쓰는 경우: 등록/수정/삭제가 아니라 단순히 DB에서 데이터를 조회해서 화면에 보여줄 때 (예: 회원정보 수정 폼 이동, 마이페이지 이동, 게시글 상세보기)
	         * sendRedirect를 쓰는 경우: DB의 데이터를 변경(INSERT, UPDATE, DELETE)하거나 로그아웃/회원탈퇴처럼 세션 상태를 바꿀 때 (새로고침 중복 방지 목적)
	         * 
	         * 
	         * 
	         * */
	           
	         else if(result<=0) { 
	           
	            request.setAttribute("errorMsg", "아이디 또는 비밀번호가 틀렸습니다.");//에러메세지를 설정하고 request에 저장
	            request.getRequestDispatcher("MemberDelete.jsp").forward(request, response);//제어권을 login.jsp로 이동시키고 애러메시지도 같이 보냄
	        }
	    }
	
	
	
	
}
