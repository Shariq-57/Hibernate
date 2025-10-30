package com.inforbeans.assignment_61_ques_3;

import java.sql.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Member {
	@Id
	private int memberId;
	private String name;
	@Column(unique=true)
	private String email;
	@Column(unique=true)
	private int phoneNumber;
	private String membershipType;
	private Date joinDate;
	public Member() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Member(int memberId, String name, String email, int phoneNumber, String membershipType, Date joinDate) {
		super();
		this.memberId = memberId;
		this.name = name;
		this.email = email;
		this.phoneNumber = phoneNumber;
		this.membershipType = membershipType;
		this.joinDate = joinDate;
	}
	public int getMemberId() {
		return memberId;
	}
	public void setMemberId(int memberId) {
		this.memberId = memberId;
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
	public int getPhoneNumber() {
		return phoneNumber;
	}
	public void setPhoneNumber(int phoneNumber) {
		this.phoneNumber = phoneNumber;
	}
	public String getMembershipType() {
		return membershipType;
	}
	public void setMembershipType(String membershipType) {
		this.membershipType = membershipType;
	}
	public Date getJoinDate() {
		return joinDate;
	}
	public void setJoinDate(Date joinDate) {
		this.joinDate = joinDate;
	}
	@Override
	public String toString() {
		return "Member [memberId=" + memberId + ", name=" + name + ", email=" + email + ", phoneNumber=" + phoneNumber
				+ ", membershipType=" + membershipType + ", joinDate=" + joinDate + "]";
	}
	
	
}

