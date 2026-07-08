package com.ibm.model;

public class User {

	private int userid;
	private String firstname;
	private String lastname;
	private String email;
	private String password;
	private String contactno;
	private String RentalProductID;
	private String ProductID;
	
	public String getRentalProductID() {
		return RentalProductID;
	}
	public void setRentalProductID(String rentalProductID) {
		RentalProductID = rentalProductID;
	}
	public String getProductID() {
		return ProductID;
	}
	public void setProductID(String productID) {
		ProductID = productID;
	}
	public int getUserid() {
		return userid;
	}
	public void setUserid(int userid) {
		this.userid = userid;
	}
	public String getFirstname() {
		return firstname;
	}
	public void setFirstname(String firstname) {
		this.firstname = firstname;
	}
	public String getLastname() {
		return lastname;
	}
	public void setLastname(String lastname) {
		this.lastname = lastname;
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
	public String getContactno() {
		return contactno;
	}
	public void setContactno(String contactno) {
		this.contactno = contactno;
	}
	public User(int userid, String firstname, String lastname, String email, String password, String contactno) {
		super();
		this.userid = userid;
		this.firstname = firstname;
		this.lastname = lastname;
		this.email = email;
		this.password = password;
		this.contactno = contactno;
	}
	
	
	
	
	
}
