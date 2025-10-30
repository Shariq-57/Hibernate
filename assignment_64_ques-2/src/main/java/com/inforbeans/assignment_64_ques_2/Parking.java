package com.inforbeans.assignment_64_ques_2;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Parking {
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Id
	private int id;
	private String spot_number;
	private String location;
	public Parking() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Parking(int id, String spot_number, String location) {
		super();
		this.id = id;
		this.spot_number = spot_number;
		this.location = location;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	@Override
	public String toString() {
		return "Parking [id=" + id + ", spot_number=" + spot_number + ", location=" + location + "]";
	}
	public String getSpot_number() {
		return spot_number;
	}
	public void setSpot_number(String spot_number) {
		this.spot_number = spot_number;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	
	
}
