package com.inforbeans.assignment_66_ques_3;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;

@Entity
public class Students {
	@Id
	private int stuId;
	private String stuName;
	@ManyToMany(cascade=CascadeType.ALL, mappedBy="students")
	private Set<Courses>  courses = new HashSet<>();
	public Students() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Students(int stuId, String stuName, Set<Courses> courses) {
		super();
		this.stuId = stuId;
		this.stuName = stuName;
		this.courses = courses;
	}
	public int getStuId() {
		return stuId;
	}
	public void setStuId(int stuId) {
		this.stuId = stuId;
	}
	public String getStuName() {
		return stuName;
	}
	public void setStuName(String stuName) {
		this.stuName = stuName;
	}
	public Set<Courses> getCourses() {
		return courses;
	}
	public void setCourses(Set<Courses> courses) {
		this.courses = courses;
	}
	@Override
	public String toString() {
		return "Students [stuId=" + stuId + ", stuName=" + stuName + "]";
	}
	
}
