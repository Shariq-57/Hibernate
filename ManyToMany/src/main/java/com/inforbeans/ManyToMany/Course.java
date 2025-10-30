package com.inforbeans.ManyToMany;

import java.util.ArrayList;
import java.util.List;

import javax.annotation.processing.Generated;

import com.infobeans.assignment__60_ques_1.Student;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;

@Entity
public class Course {
	@GeneratedValue(strategy=GenerationType.AUTO)
	@Id
	private int courseId;
	private String courseName;
	@ManyToMany(cascade=CascadeType.ALL)
	private List<Student> student = new ArrayList<>();
	public Course() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Course(int courseId, String courseName, List<Student> student) {
		super();
		this.courseId = courseId;
		this.courseName = courseName;
		this.student = student;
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
	public List<Student> getStudent() {
		return student;
	}
	public void setStudent(List<Student> student) {
		this.student = student;
	}
	@Override
	public String toString() {
		return "Course [courseId=" + courseId + ", courseName=" + courseName + ", student=" + student + "]";
	}
	
}
