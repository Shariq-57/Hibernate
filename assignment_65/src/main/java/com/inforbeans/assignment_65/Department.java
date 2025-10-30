package com.inforbeans.assignment_65;

import java.util.List;
import java.util.ArrayList;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
@Entity
public class Department {
	@Id
	private int deptId; 
	private String deptName; 
	private String location; 
	@OneToMany(cascade=CascadeType.ALL, mappedBy = "department")
	private List<Employee> employee = new ArrayList<Employee>();
	
		
		public Department(int deptId, String deptName, String location, List<Employee> employee) {
		super();
		this.deptId = deptId;
		this.deptName = deptName;
		this.location = location;
		this.employee = employee;
	}
	public Department() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public int getDeptId() {
		return deptId;
	}
	public void setDeptId(int deptId) {
		this.deptId = deptId;
	}
	public String getDeptName() {
		return deptName;
	}
	public void setDeptName(String deptName) {
		this.deptName = deptName;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public List<Employee> getEmployee() {
		return employee;
	}
	public void setEmployee(List<Employee> employee) {
		this.employee = employee;
	}

	@Override
	public String toString() {
		return "Department [deptId=" + deptId + ", deptName=" + deptName + ", location=" + location + ", employee="
				+", employeeCount=" + (employee != null ? employee.size() : 0) + "]";
	}

	

}
