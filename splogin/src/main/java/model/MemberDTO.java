package model;





	public class MemberDTO {
		
		
	    private String UserId;
	    private String UserName;
        private String UserPw;// 일반적으로 보안을 이유로 dto에는 비번이 포함되지 않는다 // dto에 비번이 필요한지 아닌지를 잘 판단해서 설계할것
	    //회원가입을 위해 이메일 성별추가
	    private String UserEmail;
	    private String Gender;
	    private int LoginNum;
	    private String Status;
	    
	    
	    
	    
	    
	    
		public String getStatus() {
			return Status;
		}
		public void setStatus(String status) {
			Status = status;
			
			
		}
		public int getLoginNum() {
			return LoginNum;
		}
		public void setLoginNum(int loginNum) {
			LoginNum = loginNum;
		}
		
		
		public String getUserId() {
			return UserId;
		}
		public void setUserId(String userId) {
			UserId = userId;
		}
		public String getUserName() {
			return UserName;
		}
		public void setUserName(String userName) {
			UserName = userName;
		}
		public String getUserPw() {
			return UserPw;
		}
		public void setUserPw(String userPw) {
			UserPw = userPw;
		}
		public String getUserEmail() {
			return UserEmail;
		}
		public void setUserEmail(String userEmail) {
			UserEmail = userEmail;
		}
		public String getGender() {
			return Gender;
		}
		public void setGender(String gender) {
			Gender = gender;
		}
	    
	    
		
	    
		
	    
		
	    
	    // Getters and Setters
	    
	 
		
	}

