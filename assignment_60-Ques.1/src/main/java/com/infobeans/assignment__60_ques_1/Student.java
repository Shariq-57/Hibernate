package com.infobeans.assignment__60_ques_1;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="info_student")
public class Student {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int id; 
	@Column( unique=true)
	private int rollNumber ;
	@Column(name="fullName", nullable=false)
	private String name;
	@Column(nullable=false)
	private String course;
	@Column( unique=true)

	private String email;
	private int yearOfStudy; 
	public Student() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Student(int id ,int rollNumber, String name, String course, String email, int yearOfStudy) {
		super();
		this.id = id;
		this.rollNumber = rollNumber;
		this.name = name;
		this.course = course;
		this.email = email;
		this.yearOfStudy = yearOfStudy;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public int getRollNumber() {
		return rollNumber;
	}
	public void setRollNumber(int rollNumber) {
		this.rollNumber = rollNumber;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getCourse() {
		return course;
	}
	public void setCourse(String course) {
		this.course = course;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public int getYearOfStudy() {
		return yearOfStudy;
	}
	public void setYearOfStudy(int yearOfStudy) {
		this.yearOfStudy = yearOfStudy;
	}
	@Override
	public String toString() {
		return "Student [rollNumber=" + rollNumber + ", name=" + name + ", course=" + course + ", email=" + email
				+ ", yearOfStudy=" + yearOfStudy + "]";
	}
	

}
