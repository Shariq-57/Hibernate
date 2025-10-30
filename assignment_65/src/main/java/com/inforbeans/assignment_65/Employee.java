package com.inforbeans.assignment_65;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Employee {
     @Id
	 private int id;
	 private String name;	
     private String degination;
     private double salary;
     @ManyToOne (cascade=CascadeType.ALL)
     @JoinColumn(name = "deptId") 
     private Department department;

public Employee(int id, String name, String degination, double salary, Department department) {
	super();
	this.id = id;
	this.name = name;
	this.degination = degination;
	this.salary = salary;
	this.department = department;
}
public Employee() {
	super();
	// TODO Auto-generated constructor stub
}

public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public String getDegination() {
	return degination;
}
public void setDegination(String degination) {
	this.degination = degination;
}
public double getSalary() {
	return salary;
}
public void setSalary(double salary) {
	this.salary = salary;
}
public Department getDepartment() {
	return department;
}
public void setDepartment(Department department) {
	this.department = department;
}


@Override
public String toString() {
	return "Employee [id=" + id + ", name=" + name + ", degination=" + degination + ", salary=" + salary
			+            ", departmentId=" + (department != null ? department.getDeptId() : null) + "]";

}
}
