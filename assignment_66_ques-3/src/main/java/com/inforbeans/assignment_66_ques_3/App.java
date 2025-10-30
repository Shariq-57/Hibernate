package com.inforbeans.assignment_66_ques_3;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

public class App 
{
    public static void main( String[] args )
    {
    	 System.out.println( "enter in new world" );
         Scanner sc = new Scanner(System.in);
         StandardServiceRegistry registry = new StandardServiceRegistryBuilder().configure("hibernate.cfg.xml").build();
         SessionFactory sessionFactory = new MetadataSources(registry).buildMetadata().buildSessionFactory();
         Session session = sessionFactory.openSession();
         
         while(true) {
         	System.out.println("1. Add Course with Students\r\n"
         			+ "2. Create a new course and enroll multiple students into it.\r\n"
         			+ "3. Enroll an Existing Student into a Course\r\n"
         			+ "4. Given student ID & course ID → link them (update association).\r\n"
         			+ "5. View All Students with Their Courses\r\n"
         			+ "6. View All Courses with Their Students\r\n"
         			+ "7. Update Course Name by Course ID\r\n"
         			+ "8. Update Student Details by Student ID\r\n"
         			+ "9. Modify student name/age.");
             int choice = sc.nextInt();
             sc.nextLine();
             switch(choice) {
             case 1 : 
            	Transaction ts = session.beginTransaction();
            	System.out.println("enter course Id :");
            	int courseId = sc.nextInt();
            	sc.nextLine();
            	System.out.println("enter course name:");
            	String courseName = sc.nextLine();
            	
            	Courses c = new Courses();
            	c.setCourseId(courseId);
            	c.setCourseName(courseName);
            	
            	System.out.println("enter student Id :");
            	int studentId = sc.nextInt();
            	sc.nextLine();
            	System.out.println("enter student name:");
            	String studentName = sc.nextLine();
            	Students s = new Students();
            	s.setStuId(studentId);
            	s.setStuName(studentName);
            	s.getCourses().add(c);
            	c.getStudents().add(s);
            	
            	session.persist(c);
             	ts.commit();
                break;
             
             case 2 : 
             	Transaction ts2 = session.beginTransaction();
            	System.out.println("enter course Id :");
            	int cId = sc.nextInt();
            	sc.nextLine();
            	System.out.println("enter course name:");
            	String cName = sc.nextLine();
            	
            	Courses c1 = new Courses();
            	c1.setCourseId(cId);
            	c1.setCourseName(cName);
            	
            	System.out.println("enter how many student you want to add : ");
            	int n = sc.nextInt();
            	
            	for(int i=0; i<n; i++) {
            		System.out.println("enter student Id :");
                	int sId = sc.nextInt();
                	sc.nextLine();
                	System.out.println("enter student name:");
                	String sName = sc.nextLine();
                	Students s1 = new Students();
                	s1.setStuId(sId);
                	s1.setStuName(sName);
                	s1.getCourses().add(c1);
                	c1.getStudents().add(s1);
                	
            	}
            	session.persist(c1);
             	ts2.commit();

             	break;
             	
             case 3 :
            	    Transaction t3 = session.beginTransaction();
            	    System.out.println("Enter existing Student Id:");
            	    int studentId1 = sc.nextInt();
            	    sc.nextLine();
            	    Students s2 = session.get(Students.class, studentId1);
            	    
            	    System.out.println("Enter existing courses Id:");
            	    int courses1 = sc.nextInt();
            	    sc.nextLine();
            	    Courses c2 = session.get(Courses.class, courses1);
            	    
            	    if(s2!= null && c2 !=null) {
            	    	c2.getStudents().add(s2);
            	    	s2.getCourses().add(c2);
                    	session.persist(s2);
                     	t3.commit();
            	    	System.out.println("student successfully added.");
            	    } else {
            	    	System.out.println("courses1 or students is not found");
            	    }            	    
            	    break;
            	
             case 4 :
            	    Transaction ts3 = session.beginTransaction();
            	    System.out.println("Enter Student Id:");
            	    int stId = sc.nextInt();
            	    sc.nextLine();
                    Students s3 = session.get(Students.class, stId);
            	    
            	    System.out.println("Enter existing courses Id:");
            	    int courses2 = sc.nextInt();
            	    sc.nextLine();
            	    Courses c3 = session.get(Courses.class, courses2);
            	    
            	    if(s3!= null && c3 !=null) {
            	    	c3.getStudents().add(s3);
            	    	s3.getCourses().add(c3);
                    	session.merge(s3);
                    	ts3.commit();
            	    	System.out.println("student successfully added.");
            	    } else {
            	    	System.out.println("courses1 or students is not found");
            	    }            	    

            	    break;

            	case 5 :
            	    List<Students> stu = session.createQuery("from Students", Students.class).getResultList();
            	    if(stu != null) {
            	    	for(Students val:stu) {
            	    		System.out.println(val);
            	    		for(Courses val1:val.getCourses()) {
                	    		System.out.println(val1);
            	    		}
            	    	}
            	    } else {
            	    	System.out.println("not found any student");
            	    }

            	    break;

            	case 6 :
            	    Transaction ts5 = session.beginTransaction();
            	    List<Courses> clu = session.createQuery("from Courses", Courses.class).getResultList();
            	    if(clu != null) {
            	    	for(Courses val:clu) {
            	    		System.out.println(val);
            	    		for(Students val1:val.getStudents()) {
                	    		System.out.println(val1);
            	    		}
            	    	}
            	    } else {
            	    	System.out.println("not found any Courses");
            	    }
            	    break;

            	case 7 :
            	    Transaction ts6 = session.beginTransaction();
                	System.out.println("enter course Id for update courses name:");
                	int cId1 = sc.nextInt();
                	sc.nextLine();
                	
                	
                	Courses cou2 = session.get(Courses.class, cId1);
                	if(cou2 != null) {
                		System.out.println("enter new course name .");
                		String newName = sc.nextLine();
                		
                		cou2.setCourseName(newName);
                		session.merge(cou2);
                		ts6.commit();
                	}
            	    break;

            	case 8 :
            	    Transaction ts7 = session.beginTransaction();
                	System.out.println("enter Students Id for update student name:");
                	int SId = sc.nextInt();
                	sc.nextLine();
                	
                   	Students stu2 = session.get(Students.class, SId);
                	if(stu2 != null) {
                		System.out.println("enter new Students name .");
                		String newName = sc.nextLine();
                		
                		stu2.setStuName(newName);
                		session.merge(stu2);
                		ts7.commit();
                	}
            	    break;

            	case 9 :
            	    Transaction ts8 = session.beginTransaction();
                  	System.out.println("enter Students Id for update student name and age :");
                	int SId1 = sc.nextInt();
                	sc.nextLine();
                	
                   	Students stu21 = session.get(Students.class, SId1);
                	if(stu21 != null) {
                		System.out.println("enter new Students name .");
                		String newName = sc.nextLine();
                		
                		stu21.setStuName(newName);
                		session.merge(stu21);
                		ts8.commit();
                	}
            	    
            	    break;
            	     	
             case 11 : 
             	System.out.println("exit successfully.");	
                 session.close();
                 sessionFactory.close();
                 return;
              
             default : System.out.println("enter valid case .");     
             	
             }
         }         
    }
}
