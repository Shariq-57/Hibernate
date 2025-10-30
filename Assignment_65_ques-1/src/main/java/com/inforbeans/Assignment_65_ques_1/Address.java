package com.inforbeans.Assignment_65_ques_1;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
public class Address {
@Id
private int id;
private String address;
@OneToOne(cascade=CascadeType.ALL)
private Employee employee;
public Address() {
	super();
	// TODO Auto-generated constructor stub
}
public Address(int id, String address, Employee employee) {
	super();
	this.id = id;
	this.address = address;
	this.employee = employee;
}
public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
}
public String getAddress() {
	return address;
}
public void setAddress(String address) {
	this.address = address;
}
public Employee getEmployee() {
	return employee;
}
public void setEmployee(Employee employee) {
	this.employee = employee;
}
@Override
public String toString() {
	return "Address [id=" + id + ", address=" + address + "]";
}

}
