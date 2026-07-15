package com.suraj.entity;

public class Student {

	private int rollNo;
	private String name;
	private String email;
	private int marks;
	
	
	
	
	public Student(int rollNo, String name, String email, int marks) {
		super();
		this.rollNo = rollNo;
		this.name = name;
		this.email = email;
		this.marks = marks;
	}
	public int getRollNo() {
		return rollNo;
	}
	public void setRollNo(int rollNo) {
		this.rollNo = rollNo;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public int getMarks() {
		return marks;
	}
	public void setMarks(int marks) {
		this.marks = marks;
	}
	@Override
	public String toString() {
		return "Student [rollNo=" + rollNo + ", name=" + name + ", email=" + email + ", marks=" + marks + "]";
	}
	
	
}
