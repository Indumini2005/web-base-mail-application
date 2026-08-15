package com.cji.dto;


public class UserDTO {
    private int userId;
    private String userName;
    private String email;

   


	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}
	
	public String toString() {
        return "UserDTO{" +
                "userName='" + userName+ '\'' +
                '}';
    }
	
}
