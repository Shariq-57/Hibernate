package com.inforbeans.assignment_60_ques_2;

import java.sql.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="info_Employee)")
public class Employee {
	@Id
	@GeneratedValue(strategy= GenerationType.AUTO)
	private int EmployeeID;
	@Column(unique=true)
	private int EmployeeCode;
	@Column(nullable=false)
	private String Name;
	@Column(nullable=false)
	private String Department;
	private double Salary;
	private String Status = "active";
	private Date JoiningDate;
	public Employee() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Employee(int employeeID, int employeeCode, String name, String department, double salary, String status,
			Date joiningDate) {
		super();
		EmployeeID = employeeID;
		EmployeeCode = employeeCode;
		Name = name;
		Department = department;
		Salary = salary;
		Status = status;
		JoiningDate = joiningDate;
	}
	public int getEmployeeID() {
		return EmployeeID;
	}
	public void setEmployeeID(int employeeID) {
		EmployeeID = employeeID;
	}
	public int getEmployeeCode() {
		return EmployeeCode;
	}
	public void setEmployeeCode(int employeeCode) {
		EmployeeCode = employeeCode;
	}
	public String getName() {
		return Name;
	}
	public void setName(String name) {
		Name = name;
	}
	public String getDepartment() {
		return Department;
	}
	public void setDepartment(String department) {
		Department = department;
	}
	public double getSalary() {
		return Salary;
	}
	public void setSalary(double salary) {
		Salary = salary;
	}
	public String getStatus() {
		return Status;
	}
	public void setStatus(String status) {
		Status = status;
	}
	public Date getJoiningDate() {
		return JoiningDate;
	}
	public void setJoiningDate(Date joiningDate) {
		JoiningDate = joiningDate;
	}
	@Override
	public String toString() {
		return "Employee [EmployeeID=" + EmployeeID + ", EmployeeCode=" + EmployeeCode + ", Name=" + Name
				+ ", Department=" + Department + ", Salary=" + Salary + ", Status=" + Status + ", JoiningDate="
				+ JoiningDate + "]";
	}
	
}
