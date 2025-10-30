package com.inforbeans.assignment_65_ques_2;

import java.sql.Date;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
public class Passport {
	@Id
	private String pasportId;
	private Date issuedDate;
	@OneToOne(cascade = CascadeType.ALL)
	private Citizen citizen;
	public Passport() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Passport(String pasportId, Date issuedDate, Citizen citizen) {
		super();
		this.pasportId = pasportId;
		this.issuedDate = issuedDate;
		this.citizen = citizen;
	}
	public String getPasportId() {
		return pasportId;
	}
	public void setPasportId(String pasportId) {
		this.pasportId = pasportId;
	}
	public Date getIssuedDate() {
		return issuedDate;
	}
	public void setIssuedDate(Date issuedDate) {
		this.issuedDate = issuedDate;
	}
	public Citizen getCitizen() {
		return citizen;
	}
	public void setCitizen(Citizen citizen) {
		this.citizen = citizen;
	}
	@Override
	public String toString() {
		return "Passport [pasportId=" + pasportId + ", issuedDate=" + issuedDate + ", citizen=" + citizen + "]";
	}
	

}
