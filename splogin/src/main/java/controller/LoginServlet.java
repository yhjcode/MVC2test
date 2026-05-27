package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import model.MemberDAO;
import model.MemberDTO;

@WebServlet("/login.do")// 애노테이션으로 폼테그의action 이름과 매핑
public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // 로그인 폼 화면으로 이동할 때는 GET 방식 요청
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getRequestDispatcher("login.jsp").forward(request, response);
    }

    // 로그인 버튼을 눌러 데이터를 제출할 때는 POST 방식 요청
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        
        // 1. 사용자가 입력한 값 뽑기
        String id = request.getParameter("id");// 이 매개변수가 인풋테그 name과 일치해야 한다
        String pw = request.getParameter("pw");
        
        // 2. Model(DAO)에 로그인 검증 위임
        MemberDAO dao = new MemberDAO();
        MemberDTO user = dao.loginCheck(id, pw);
        
        if(user != null) { // 로그인 성공
            // 로그인 상태를 유지하기 위해 세션(Session) 가방에 회원 정보 저장
            HttpSession session = request.getSession();
            session.setAttribute("loginUser", user);
            
            // 메인 페이지로 이동 (URL이 바뀌도록 Redirect)
            response.sendRedirect("main.jsp");
        } else { // 로그인 실패
            // 에러 메시지를 담아서 로그인 폼으로 돌아감 (Forward)
            request.setAttribute("errorMsg", "아이디 또는 비밀번호가 틀렸습니다.");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
    }
}
