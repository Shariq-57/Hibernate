package com.inforbeans.association;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;

@Entity
public class Student {
	@Id
	private int rollNo; 
	private String name;
	private int marks;
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name="leptop_details")
	private Leptop leptop;
	public Student() {
	super();	
		// TODO Auto-generated constructor stub
	}
	public Student(int rollNo, String name, int marks, Leptop leptop) {
		super();
		this.rollNo = rollNo;
		this.name = name;
		this.marks = marks;
		this.leptop = leptop;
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
	public int getMarks() {
		return marks;
	}
	public void setMarks(int marks) {
		this.marks = marks;
	}
	public Leptop getLeptop() {
		return leptop;
	}
	public void setLeptop(Leptop leptop) {
		this.leptop = leptop;
	}
	@Override
	public String toString() {
		return "Student [rollNo=" + rollNo + ", name=" + name + ", marks=" + marks + ", leptop=" + leptop + "]";
	}
	
	

}
