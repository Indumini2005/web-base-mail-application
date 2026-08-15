package com.cji.domain;

public class User {

	private int user_id;
	private String username;
	private String email;
	private String password; 
	
	public User(int user_id, String username, String email) {
        this.setUser_id(user_id);
        this.setUsername(username);
        this.setEmail(email);
        this.setPassword(password);
    }
	
	
	public User() {
		// TODO Auto-generated constructor stub
	}


	public int getUser_id() {
		return user_id;
	}


	public void setUser_id(int user_id) {
		this.user_id = user_id;
	}


	public String getUsername() {
		return username;
	}


	public void setUsername(String username) {
		this.username = username;
	}


	public String getEmail() {
		return email;
	}


	public void setEmail(String email) {
		this.email = email;
	}


	public String getPassword() {
		return password;
	}


	public void setPassword(String password) {
		this.password = password;
	}
}
