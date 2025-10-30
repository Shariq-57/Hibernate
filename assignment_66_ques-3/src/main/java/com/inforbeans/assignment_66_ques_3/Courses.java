package com.inforbeans.assignment_66_ques_3;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;

@Entity
public class Courses {
	@Id
	private int courseId;
	private String courseName;
	@ManyToMany(cascade=CascadeType.ALL)
	private Set<Students> students = new HashSet<>();
	public Courses() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Courses(int courseId, String courseName, Set<Students> students) {
		super();
		this.courseId = courseId;
		this.courseName = courseName;
		this.students = students;
	}
	public int getCourseId() {
		return courseId;
	}
	public void setCourseId(int courseId) {
		this.courseId = courseId;
	}
	public String getCourseName() {
		return courseName;
	}
	public void setCourseName(String courseName) {
		this.courseName = courseName;
	}
	public Set<Students> getStudents() {
		return students;
	}
	public void setStudents(Set<Students> students) {
		this.students = students;
	}
	@Override
	public String toString() {
		return "Courses [courseId=" + courseId + ", courseName=" + courseName + ", students=" + students + "]";
	}
	

}
