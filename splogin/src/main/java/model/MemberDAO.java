package model;
import java.sql.*;
public class MemberDAO {
	

	

	    // DB 연결 정보 (본인 오라클 설정에 맞게 수정)
	    private String url = "jdbc:oracle:thin:@localhost:1521:orcl";
	    private String uid = "scott"; // 본인 DB 계정
	    private String upw = "tiger"; // 본인 DB 비밀번호

	    public MemberDTO loginCheck(String id, String pw) {
	        MemberDTO dto = null;
	        Connection conn = null;
	        PreparedStatement pstmt = null;
	        ResultSet rs = null;
	        
	        String sql = "SELECT username FROM member_test WHERE userid = ? AND userpwd = ?";
	        
	        try {
	            Class.forName("oracle.jdbc.driver.OracleDriver");
	            conn = DriverManager.getConnection(url, uid, upw);
	            pstmt = conn.prepareStatement(sql);
	            pstmt.setString(1, id);
	            pstmt.setString(2, pw);
	            rs = pstmt.executeQuery();
	            
	            if(rs.next()) { // 일치하는 회원이 있다면
	                dto = new MemberDTO();
	                dto.setUserId(id);
	                dto.setUserName(rs.getString("username"));
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	        } finally {
	            try { if(rs != null) rs.close(); if(pstmt != null) pstmt.close(); if(conn != null) conn.close(); } catch(Exception e) {}
	        }
	        return dto; // 로그인 실패 시 null 반환, 성공 시 회원정보 반환
	    
	}

}
