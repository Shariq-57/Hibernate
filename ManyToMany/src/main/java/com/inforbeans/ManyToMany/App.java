package com.inforbeans.ManyToMany;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

import com.infobeans.assignment__60_ques_1.Student;

public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );
        Scanner sc = new Scanner(System.in);
        StandardServiceRegistry registry = new StandardServiceRegistryBuilder().configure("hibernate.cfg.xml").build();
        SessionFactory sessionFactory = new MetadataSources(registry).buildMetadata().buildSessionFactory();
        Session session = sessionFactory.openSession();
        
        while(true) {
        	System.out.println("1.Add Student with Courses\r\n"
        			+ "2.Create a new student and assign them to multiple courses.\r\n"
        			+ "3.Saving the student should also save course mappings.\r\n"
        			+ "4.Add Course with Students\r\n"
        			+ "5.Create a new course and enroll multiple students into it.\r\n"
        			+ "6.Enroll an Existing Student into a Course\r\n"
        			+ "7.Given student ID & course ID → link them (update association).\r\n"
        			+ "8.View All Students with Their Courses\r\n"
        			+ "9.View All Courses with Their Students\r\n"
        			+ "10.Update Course Name by Course ID\r\n"
        			+ "11.Change the name of a course.\r\n"
        			+ "12.Update Student Details by Student ID\r\n"
        			+ "13.Modify student name/age.");
        	System.out.println("enter choice:");
        	int choice = sc.nextInt();
        	sc.nextLine();
        	switch(choice) {
        	case 1 :      		
        		System.out.println("enter number courses you create.");
        		int cn = sc.nextInt();
            	sc.nextLine();
        		for(int i=0; i<cn; i++) {
            		System.out.println("enter courseName : ");
            		String courseName = sc.nextLine();
            		Course c = new Course();
            		c.setCourseName(courseName);
            		
            		System.out.println("enter how much student you add in this course:");
            		int sn = sc.nextInt();
                	sc.nextLine();
            		for(int j=0; j<sn; j++) {
            			System.out.println("enter student name:");
            			String name = sc.nextLine();
            			
            			System.out.println("enter student age:");
            			int age = sc.nextInt();
                    	sc.nextLine();
            			Student s = new Student();
            			s.setName(name);
            			
            		}
        		}

        	
        	}
        }
        
    }
}
