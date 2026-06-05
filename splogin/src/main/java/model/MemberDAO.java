package model;
import java.sql.*;
public class MemberDAO {
	

	

	    // DB 연결 정보 (본인 오라클 설정에 맞게 수정)
	    private String url = "jdbc:oracle:thin:@localhost:1521:orcl";
	    private String uid = "scott"; // 본인 DB 계정
	    private String upw = "tiger"; // 본인 DB 비밀번호

	    public MemberDTO loginCheck(String id, String pw) {
	        MemberDTO dto = null;  //리턴값으로 내보낼 dto객체 생성
	        Connection conn = null; // db와 세션연결한 객체를 참조할 참조변수 생성
	        PreparedStatement pstmt = null; // db로 쿼리문을 보내기전에 미리 컴파일하고 보관할 변수 생성(보안도 관련됨)
	        ResultSet rs = null; //db로부터 받아온 쿼리걀과를 텍스트형태로 보관할 변수생성
	        
	        String sql = "SELECT userpw ,username FROM member_test1 WHERE USERID = ? AND STATUS ='I' ";// db에 보낼 쿼리문을 저장할 변수
	        
	        try {
	            Class.forName("oracle.jdbc.driver.OracleDriver");//우리는 오라클jdbc드라이버를 사용한다 명시
	            conn = DriverManager.getConnection(url, uid, upw);//오라클dbms주소,세션연결을 위한사용자이름,비번을 오라클서버에 전송하여 연결하여 db에 접근 가능한 세션객체를 con에 참조
	            pstmt = conn.prepareStatement(sql);//db에보낼 쿼리문을 임시저장
	            pstmt.setString(1, id);//PreparedStatement매서드를 이용해 임시저장된쿼리문내부에?를 매개값의숫자로 순서를 구분하고 매개값의 데이터로?에값지정
	           // pstmt.setString(2, pw);
	            rs = pstmt.executeQuery();//select쿼리문을 db로 보내고 해당되는 조회값을 리턴하여rs에 저장
	            
	            
	             // 로그인 성공1.비번다름0 일치하는아이디없음-1
	            if(rs.next()) { // 일치하는 회원이 있다면(rs에 저장된 값을 하나씩 읽어오고 없으면 false)
	            
	                if(rs.getString("USERPW").equals(pw)) {//만약 아이디,비번 일치
	                	
	                    dto = new MemberDTO(); //dto에 DTO객체 생성후 참조시킴
		                dto.setUserId(id);//dto에 id값저장. 
		                dto.setUserName(rs.getString("UserName"));// dto username필드에 필드에잇는 데이터중 컬럼명이username인 속성을 저장
		                dto.setLoginNum(1);
		                dto.setUserEmail(rs.getString("UserEmail"));
		                dto.setGender(rs.getString("Gender"));
		                dto.setStatus(rs.getString("Status"));
	                }else {//비번불일치
	                	
	                	dto = new MemberDTO();
	                	dto.setLoginNum(0);
	                	
	                	//출력테스트
//	                	
	                	System.out.println("입력된 pw 길이: " + pw.length() + " -> [" + pw + "]");
	                	System.out.println("DB에서 온 pw 길이: " + rs.getString("USERPW").length() + " -> [" + rs.getString("USERPW") + "]");
	                }
	            }
	            else {// 아이디불일치
	            	dto = new MemberDTO();
                	dto.setLoginNum(-1);
	            }
	            
	            // 이렇게 rs가 null인지아닌지(쿼리결과테이블이rs에 들어왓는지 아닌지)판단하고 들어왔으면(id가 일치한다는뜻)pw값이 userpw랑 입력한pw랑같은지 아닌지, 같으면 로그인성공
	            //다르면 비밀번호불일치 -- 각 상황에 맞는 리턴값을 loginNum에 저장
	            
	            
	            
	            
	            
	            
	        } catch (Exception e) {
	            e.printStackTrace();//오류 원인 출력
	        } finally {
	            try { if(rs != null) rs.close(); if(pstmt != null) pstmt.close(); if(conn != null) conn.close(); } catch(Exception e) {}
	        }//역순으로 rs,pst,con 자원 반납(예외발생과 관계없이)
	        return dto; // 로그인 실패 시 null 반환, 성공 시 dto객체 반환
	    
	}
	    
	    
	    public int join(MemberDTO dto) {
	    	
	    	
	    	int result=0;
		        Connection conn = null; // db와 세션연결한 객체를 참조할 참조변수 생성
		        PreparedStatement pstmt = null; // db로 쿼리문을 보내기전에 미리 컴파일하고 보관할 변수 생성(보안도 관련됨)
		       
		        
		        String sql = "INSERT INTO member_test1 (userid,userpw,username,useremail,gender)VALUES(?,?,?,?,?) ";// db에 보낼 쿼리문을 저장할 변수
		        
		        try {
		            Class.forName("oracle.jdbc.driver.OracleDriver");//우리는 오라클jdbc드라이버를 사용한다 명시
		            conn = DriverManager.getConnection(url, uid, upw);//오라클dbms주소,세션연결을 위한사용자이름,비번을 오라클서버에 전송하여 연결하여 db에 접근 가능한 세션객체를 con에 참조
		            pstmt = conn.prepareStatement(sql);//db에보낼 쿼리문을 임시저장
		            pstmt.setString(1, dto.getUserId());//PreparedStatement매서드를 이용해 임시저장된쿼리문내부에?를 매개값의숫자로 순서를 구분하고 매개값의 데이터로?에값지정
		            pstmt.setString(2, dto.getUserPw());
		            pstmt.setString(3,dto.getUserName() );
		            pstmt.setString(4,dto.getUserEmail());
		            pstmt.setString(5, dto.getGender());
		            result = pstmt.executeUpdate();//pstm로 sql을 완성해서 con으로 db에 쿼리문 보내고 행이추가되면1,추가된바 없으면0리턴
		            
		        } catch (Exception e) {
		            e.printStackTrace();
		        } finally {
		            try {  if(pstmt != null) pstmt.close(); if(conn != null) conn.close(); } catch(Exception e) {}
		        }//역순으로 pst,con 자원 반납(예외발생과 관계없이)
		        return result;
	    	
	    }
	    
	    
	    //if(dao.isIdDuplicate(id)) { // boolean 타입으로 매개변수로 받은 id가 db에 있는지 없는지 조회해서 있으면 true, 없으면 fales
	    // 회원가입시 발생하는 오류 처리 메서드
	    public boolean isIdDuplicate(String id ){
	    	
	    	boolean isDuplicate = false;
	    	
		        Connection conn = null; // db와 세션연결한 객체를 참조할 참조변수 생성
		        PreparedStatement pstmt = null; // db로 쿼리문을 보내기전에 미리 컴파일하고 보관할 변수 생성(보안도 관련됨)
		        ResultSet rs = null; //db로부터 받아온 쿼리걀과를 텍스트형태로 보관할 변수생성
		        
		        String sql = "SELECT COUNT(*) FROM member_test1 WHERE userid = ?";// db에 보낼 쿼리문을 저장할 변수
		        
		        try {
		            Class.forName("oracle.jdbc.driver.OracleDriver");//우리는 오라클jdbc드라이버를 사용한다 명시
		            conn = DriverManager.getConnection(url, uid, upw);//오라클dbms주소,세션연결을 위한사용자이름,비번을 오라클서버에 전송하여 연결하여 db에 접근 가능한 세션객체를 con에 참조
		            pstmt = conn.prepareStatement(sql);//db에보낼 쿼리문을 임시저장
		            pstmt.setString(1, id);//PreparedStatement매서드를 이용해 임시저장된쿼리문내부에?를 매개값의숫자로 순서를 구분하고 매개값의 데이터로?에값지정
		            rs = pstmt.executeQuery();//select쿼리문을 db로 보내고 해당되는 조회값을 리턴하여rs에 저장
		            
	
		            if(rs.next()) {
		            	
		            	 int result = rs.getInt(1);
		            	if(result >0) {
		            		isDuplicate = true;// db에 id가 이미 있을경우 (아이디가 중복될경우)
		            		
		            	}else {
		            		
		            		isDuplicate = false;//db에 아이디가 없을경우
		            		
		            		
		            	}
		            }
		            
		        } catch (Exception e) {
		            e.printStackTrace();//오류 원인 출력
		        } finally {
		            try { if(rs != null) rs.close(); if(pstmt != null) pstmt.close(); if(conn != null) conn.close(); } catch(Exception e) {}
		        }//역순으로 rs,pst,con 자원 반납(예외발생과 관계없이)
				return isDuplicate;
				
		      
	    	
	    }
	    
	    //회원탈퇴메서드 (db에서 회원탈퇴폼에서 입력받은 pw와 일치하는 행 삭제)
	    
	    public int DeleteMemer( String id, String pw ) {
	    	
	    	
	    	int result=0;
	        Connection conn = null; // db와 세션연결한 객체를 참조할 참조변수 생성
	        PreparedStatement pstmt = null; // db로 쿼리문을 보내기전에 미리 컴파일하고 보관할 변수 생성(보안도 관련됨)
	        ResultSet rs = null; //db로부터 받아온 쿼리걀과를 텍스트형태로 보관할 변수생성
	        
	        String sql =  " UPDATE MEMBER_TEST1 SET STATUS = 'D' ,D_DATE= SYSDATE WHERE USERID = ? AND  USERPW=? "; // db에 보낼 쿼리문을 저장할 변수
	        
	        try {
	            Class.forName("oracle.jdbc.driver.OracleDriver");//우리는 오라클jdbc드라이버를 사용한다 명시
	            conn = DriverManager.getConnection(url, uid, upw);//오라클dbms주소,세션연결을 위한사용자이름,비번을 오라클서버에 전송하여 연결하여 db에 접근 가능한 세션객체를 con에 참조
	            pstmt = conn.prepareStatement(sql);//db에보낼 쿼리문을 임시저장
	            pstmt.setString(1, id);//현제 로그인상태 세션에서 추출한 ID를 대입함으로 다른아이디,비번으로 접근하는걸 차단
	            pstmt.setString(2, pw);
	            result = pstmt.executeUpdate();//영향을 받은 튜플의 수를 리턴
	            

	       
	            
	        } catch (Exception e) {
	            e.printStackTrace();//오류 원인 출력
	        } finally {
	            try { if(rs != null) rs.close(); if(pstmt != null) pstmt.close(); if(conn != null) conn.close(); } catch(Exception e) {}
	        }//역순으로 rs,pst,con 자원 반납(예외발생과 관계없이)
			
			
	    	return result;
	    }
	    
	    
	    // 회원정보수정메서드
	    public int updateMem(MemberDTO dto ) {
	    	
	    	int result=0;
	        Connection conn = null; // db와 세션연결한 객체를 참조할 참조변수 생성
	        PreparedStatement pstmt = null; // db로 쿼리문을 보내기전에 미리 컴파일하고 보관할 변수 생성(보안도 관련됨)
	        ResultSet rs = null; //db로부터 받아온 쿼리걀과를 텍스트형태로 보관할 변수생성
	        
	        String sql =  " UPDATE MEMBER_TEST1 SET  USERPW = ?, USERNAME = ?, USEREMAIL = ? ,GENDER =?    WHERE USERID = ?  "; // db에 보낼 쿼리문을 저장할 변수
	        
	        try {
	            Class.forName("oracle.jdbc.driver.OracleDriver");//우리는 오라클jdbc드라이버를 사용한다 명시
	            conn = DriverManager.getConnection(url, uid, upw);//오라클dbms주소,세션연결을 위한사용자이름,비번을 오라클서버에 전송하여 연결하여 db에 접근 가능한 세션객체를 con에 참조
	            pstmt = conn.prepareStatement(sql);//db에보낼 쿼리문을 임시저장
	            pstmt.setString(1, dto.getUserPw());//현제 로그인상태 세션에서 추출한 ID를 대입함으로 다른아이디,비번으로 접근하는걸 차단
	            pstmt.setString(2, dto.getUserName());
	            pstmt.setString(2, dto.getUserEmail());
	            pstmt.setString(2, dto.getGender());
	            pstmt.setString(2, dto.getUserId());
	            
	            result = pstmt.executeUpdate();//영향을 받은 튜플의 수를 리턴
	            

	       
	            
	        } catch (Exception e) {
	            e.printStackTrace();//오류 원인 출력
	        } finally {
	            try { if(rs != null) rs.close(); if(pstmt != null) pstmt.close(); if(conn != null) conn.close(); } catch(Exception e) {}
	        }//역순으로 rs,pst,con 자원 반납(예외발생과 관계없이)
			
			
	    	return result;
	    	
	    }

}
