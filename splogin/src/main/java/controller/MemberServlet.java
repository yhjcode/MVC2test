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

@WebServlet({ "/MyPage.do", "/delete.do", "/Change.do", "/bfGetMyPage.do","/updatedIF.do" })

public class MemberServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;// 직렬화,역직렬화 인증

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String uri = request.getRequestURI(); // get방싣으로 들어온 url정보를 문자열로저장

		if (uri.endsWith("/MyPage.do")) {

			request.getRequestDispatcher("bfMypage.jsp").forward(request, response);

		} else if (uri.endsWith("delete.do")) {

			request.getRequestDispatcher("MemberDelete.jsp").forward(request, response);

		}

	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");

		String uri = request.getRequestURI();

		if (uri.endsWith("/bfGetMyPage.do")) {

			String pw1 = request.getParameter("UserPw");// 우선 입력받은 비번, 비번2를 추출해서 문자열변수에 저장
			String pw2 = request.getParameter("UserPwCheck");

			if (pw1 == null || pw1.trim().isEmpty() || pw2 == null || pw2.trim().isEmpty()) { // 입력받은 비번,비번체크 공백검사

				System.out.println("[보안 경고] 파라미터 변조 의심: 필수 항목 누락 유입됨.");
				request.setAttribute("errorMsg", "모든 필수 항목을 올바르게 입력해주세요.");
				request.getRequestDispatcher("/MemberDelete.jsp").forward(request, response);
				return; // 즉시 중단
			}

			// 비밀번호 더블체크작업
			if (!pw1.equals(pw2)) { // 비번1과 비번2가 다를 경우

				System.out.println("[보안 경고] 파라미터 변조 탐지: 비번 불일치 데이터 강제 전송됨.");

				// 사용자에게는 친절한 안내 메시지 전달
				request.setAttribute("errorMsg", "비밀번호와 비밀번호 확인이 일치하지 않습니다.");
				request.getRequestDispatcher("/join.jsp").forward(request, response);
				return; // 즉시 중단 (DB 근처에도 안 가고 리턴)

			}
			
			
			
			//MemberDAO dao = new MemberDAO();// dao객체 생성

			// 1. 현재 로그인되어 연결된 브라우저의 세션을 가져옴
			HttpSession session = request.getSession();

			// 2. 세션(해시맵 구조)에서 키값으로 DTO 객체를 추출
			MemberDTO loginUser = (MemberDTO) session.getAttribute("loginUser"); // 이 메서드는 object타입으로 리턴한다

			String id = loginUser.getUserId();// 아이디 추출- 이제 입력받은 pw와 세션에서 추출한 id로 뭘하나? db검사?

			
			
			if (loginUser != null) {
			    // 📦 request 보관함에 "member"라는 이름으로 DTO를 저장합니다.
			    request.setAttribute("member", loginUser); 
			    
			    // 🚚 데이터가 담긴 request를 가지고 MemberUpdate.jsp로 이동합니다.
			    request.getRequestDispatcher("updateMyPage.jsp").forward(request, response);
			    
			    //request.getRequestDispatcher("/join.jsp").forward(request, response);

		}
		}
		
		
		
		
		
		
		
		
		
		
		if (uri.endsWith("/updatedIF.do")) {
			
			
			MemberDTO dto = new MemberDTO();
			
			MemberDAO dao = new MemberDAO();// dao객체 생성
	
			
		        dto.setUserId(request.getParameter("UserId"));
		        dto.setUserPw(request.getParameter("UserPw"));
		        dto.setUserName(request.getParameter("UserName"));
		        dto.setUserEmail(request.getParameter("UserPw"));
		        dto.setGender(request.getParameter("Gender"));// dto에 회원정보수정값 입력후
		        
		        //회원정보db수정 메서드 호출
			
		        int result = dao.updateMem(dto);
		        
		        
		        if(result >0) {//정보수정 성공시
		        	

		        	  HttpSession session = request.getSession();//requset마다 고유번호가 있는데 이 고유번호의 request에 세션을 할당함(톰켓서버와 request를 보낸 사용자 웹르라우저간의)
		        	 session.setAttribute("successMsg", "회원정보수정이 성공적으로 완료되었습니다!");
		            session.setAttribute("loginUser", dto);//그 세션 내부의 key값을 loginuser로 설정하고 기억(로그인 세션을 유지하기위함)
		            // 메인 페이지로 이동 (URL이 바뀌도록 Redirect)
		            
		            
		            
		           response.sendRedirect("main.jsp");


		           return;

		        	
		        	
		        	
		        	
		        }
		        
		}
		
		
		
		
		
		
		
		
		
		
		
		
		
		//////////////////////////////////////////////////////////////////////////////////////////////////////////
		String pw1 = request.getParameter("UserPw");// 우선 입력받은 비번, 비번2를 추출해서 문자열변수에 저장
		String pw2 = request.getParameter("UserPwCheck");

		if (uri.endsWith("/bfGetMyPage.do")) {

			if (pw1 == null || pw1.trim().isEmpty() || pw2 == null || pw2.trim().isEmpty()) { // 입력받은 비번,비번체크 공백검사

				System.out.println("[보안 경고] 파라미터 변조 의심: 필수 항목 누락 유입됨.");
				request.setAttribute("errorMsg", "모든 필수 항목을 올바르게 입력해주세요.");
				request.getRequestDispatcher("/MemberDelete.jsp").forward(request, response);
				return; // 즉시 중단
			}

			// 비밀번호 더블체크작업
			if (!pw1.equals(pw2)) { // 비번1과 비번2가 다를 경우

				System.out.println("[보안 경고] 파라미터 변조 탐지: 비번 불일치 데이터 강제 전송됨.");

				// 사용자에게는 친절한 안내 메시지 전달
				request.setAttribute("errorMsg", "비밀번호와 비밀번호 확인이 일치하지 않습니다.");
				request.getRequestDispatcher("/join.jsp").forward(request, response);
				return; // 즉시 중단 (DB 근처에도 안 가고 리턴)

			}

			MemberDAO dao = new MemberDAO();// dao객체 생성

			// 1. 현재 로그인되어 연결된 브라우저의 세션을 가져옴
			HttpSession session = request.getSession();

			// 2. 세션(해시맵 구조)에서 키값으로 DTO 객체를 추출
			MemberDTO loginUser = (MemberDTO) session.getAttribute("loginUser"); // 이 메서드는 object타입으로 리턴한다

			String id = loginUser.getUserId();// 아이디 추출- 이제 입력받은 pw와 세션에서 추출한 id로 뭘하나? db검사?

		}

		if (uri.endsWith("/Change.do")) {

			if (pw1 == null || pw1.trim().isEmpty() || pw2 == null || pw2.trim().isEmpty()) {

				System.out.println("[보안 경고] 파라미터 변조 의심: 필수 항목 누락 유입됨.");
				request.setAttribute("errorMsg", "모든 필수 항목을 올바르게 입력해주세요.");
				request.getRequestDispatcher("/MemberDelete.jsp").forward(request, response);
				return; // 즉시 중단
			}

			// 비밀번호 더블체크작업
			if (!pw1.equals(pw2)) { // 비번1과 비번2가 다를 경우

				System.out.println("[보안 경고] 파라미터 변조 탐지: 비번 불일치 데이터 강제 전송됨.");

				// 사용자에게는 친절한 안내 메시지 전달
				request.setAttribute("errorMsg", "비밀번호와 비밀번호 확인이 일치하지 않습니다.");
				request.getRequestDispatcher("/join.jsp").forward(request, response);
				return; // 즉시 중단 (DB 근처에도 안 가고 리턴)

			}

			MemberDAO dao = new MemberDAO();// dao객체 생성

			// 1. 현재 로그인되어 연결된 브라우저의 세션을 가져옴
			HttpSession session = request.getSession();

			// 2. 세션(해시맵 구조)에서 키값으로 DTO 객체를 추출
			MemberDTO loginUser = (MemberDTO) session.getAttribute("loginUser"); // 이 메서드는 object타입으로 리턴한다

			/////////////////////////////////////////////////////////////////////////////////////

			if (loginUser != null) {
				// 4. DTO에 저장된 고유 ID(값)를 추출

				String id = loginUser.getUserId();

				int result = dao.DeleteMemer(id, pw1);// 회원삭제메서드 호

				if (result > 0) {// 튜플삭제 성공시

					session.setAttribute("msg", "회원탈퇴가 완료되었습니다. 그동안 이용해주셔서 감사합니다."); // 회원탈퇴성공후 알림

					// 1. 기존 로그인 정보(세션)만 선택해서 제거합니다.
					session.removeAttribute("loginUser");
					// 2.만약 로그인 아이디를 "loginId"라는 이름으로도 저장했다면 그것도 지워줍니다.
					session.removeAttribute("loginId");

					// 3. 기존 세션의 로그인 정보만 먼저 제거 (또는 세션을 새로 고침)
					session.removeAttribute("loginUser");

					// session.invalidate(); //세션종료

					// 4. 로그인 폼으로 주소 이동 (리다이렉트)
					response.sendRedirect("login.jsp");

				}

				/*
				 * forward를 쓰는 경우: 등록/수정/삭제가 아니라 단순히 DB에서 데이터를 조회해서 화면에 보여줄 때 (예: 회원정보 수정 폼 이동,
				 * 마이페이지 이동, 게시글 상세보기) sendRedirect를 쓰는 경우: DB의 데이터를 변경(INSERT, UPDATE,
				 * DELETE)하거나 로그아웃/회원탈퇴처럼 세션 상태를 바꿀 때 (새로고침 중복 방지 목적)
				 * 
				 * 
				 * 
				 */

				else if (result <= 0) {

					request.setAttribute("errorMsg", "아이디 또는 비밀번호가 틀렸습니다.");// 에러메세지를 설정하고 request에 저장
					request.getRequestDispatcher("MemberDelete.jsp").forward(request, response);// 제어권을 login.jsp로 이동시키고
																								// 애러메시지도 같이 보냄
				}
			} // if (loginUser != null)
			else {

				System.out.println("세션에서 아이디 추출 실패");

				request.setAttribute("errorMsg", "아이디 또는 비밀번호가 틀렸습니다.");// 에러메세지를 설정하고 request에 저장
				request.getRequestDispatcher("MemberDelete.jsp").forward(request, response);// 제어권을 login.jsp로 이동시키고
																							// 애러메시지도 같이 보냄

			}
//////////////////////////////////////////////////////////////////////////////////
/// 
/// 

		}
	}
}
