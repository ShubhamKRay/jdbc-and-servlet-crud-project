package com.hcl.jdbc_and_servlet_crud_project.dto;

public class User {
	private int id;
	private String Email;
	private String password;

	public User() {
		super();
	}

	public User(int id, String email, String password) {
		super();
		this.id = id;
		Email = email;
		this.password = password;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getEmail() {
		return Email;
	}

	public void setEmail(String email) {
		Email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

}
