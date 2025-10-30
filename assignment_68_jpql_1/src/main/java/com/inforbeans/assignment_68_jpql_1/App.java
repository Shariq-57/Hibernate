package com.inforbeans.assignment_68_jpql_1;

import java.util.List;
import java.util.Scanner;

import org.hibernate.internal.build.AllowSysOut;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class App 
{
    public static void main( String[] args )
    {
    	Scanner sc = new Scanner(System.in);
        System.out.println( "Hello World!" );
        
          EntityManagerFactory factory = Persistence.createEntityManagerFactory("MyUnit");
          EntityManager em = factory.createEntityManager();
          
          while(true) {
        	  System.out.println("1.Insert a new Student record.\r\n"
        	  		+ "2.Display all Students.\r\n"
        	  		+ "3.Find a Student by ID.\r\n"
        	  		+ "4.Search Students by Course name (use partial match).\r\n"
        	  		+ "5.Update Student Marks by ID.\r\n"
        	  		+ "6.Delete Student by ID.\r\n"
        	  		+ "7.Find all Students with Marks above a given value.\r\n"
        	  		+ "8.Count the number of Students enrolled in a given Course.\r\n"
        	  		+ "9.Find the Student with the highest marks.\r\n"
        	  		+ "10.Display Students enrolled after a given year.\r\n"
        	  		+ "11.Display Students in descending order of marks.\r\n"
        	  		+ "12.Exit");
          	System.out.println("enter choice");
          	int choice = sc.nextInt();
          	sc.nextLine();
          	switch(choice) {
          	case 1 :
          	   em.getTransaction().begin();
          		System.out.println("enter name");
          		String name = sc.nextLine();
          		System.out.println("enter marks");
          		int marks = sc.nextInt();
          		sc.nextLine();
          		System.out.println("enter email");
          		String email = sc.nextLine();
          		System.out.println("enter course");
          		String course = sc.nextLine();
          		System.out.println("enter enrollmentYear");
          		int enrollmentYear = sc.nextInt();
          	    sc.nextLine();

                Student p = new Student();
                p.setCourse(course);
                p.setName(name);
                p.setEmail(email);
                p.setEnrollmentYear(enrollmentYear);
                p.setMarks(marks);
                  em.persist(p);
                  em.getTransaction().commit();
                                  
              break;
              
          	case 2 : 
          		List<Student> p1 = em.createQuery("from Student").getResultList();
          		if (p1 != null) {
          			for(Student val:p1) {
          				System.out.println(val);
          			}
          		} else {
          			System.out.println("not found.");
          		}
          		break;

          	case 3 :
          		System.out.println("enter Student id for fatch");
          		int pId1 = sc.nextInt();
          		sc.nextLine();
          		Student p2 = em.createQuery("from Student where id = :id",Student.class).setParameter("id", pId1).getSingleResult();
          		if(p2 != null) {
          			System.out.println(p2);
          		} else {
          			System.out.println("not found.");
          		}
          		break;
          		
          	 case 4 :       		          		
          		System.out.println("search Student by course name: ");
          		String pId2= sc.nextLine();
          		List<Student> p3 = em.createQuery("from Student where course = :course",Student.class).setParameter("course", pId2).getResultList();
          		if(p3 != null) {
          			for(Student val:p3) {
          				System.out.println(val);
          			}
          		} else {
          			System.out.println("not found.");
          		}
          		break;

          	 case 5 :   
          		 System.out.println("Update Student Marks by ID.: ");
          		 int pId3= sc.nextInt();
           		 sc.nextLine();
          		 Student p4 = em.createQuery("from Student where id = :id",Student.class).setParameter("id", pId3).getSingleResult();
          		 if(p4 != null) {
              		 System.out.println("enter new marks: ");
              		 int newMarks= sc.nextInt();
              		 sc.nextLine();
          			 p4.setMarks(newMarks);
          		     System.out.println("updated successfully");     			
          		 } else {
          			 System.out.println("not found.");
          		 }
           		break;
          	 case 6 : 
            	   em.getTransaction().begin();
          		 System.out.println("delete Student by ID.: ");
          		 int pId4= sc.nextInt();
          		 sc.nextLine();
          		 int p5 = em.createQuery("delete Student where id = :id").setParameter("id", pId4).executeUpdate();
          		em.getTransaction().commit();
          		 if(p5 > 0) {
          			 System.out.println("deleted successfully");     			
          		 } else {
          			 System.out.println("not found.");
          		 }
          		 break;
          	 case 7 :  
          		 System.out.println("Find all Students with Marks above a given value. -- enter n : ");
          		 int pId5= sc.nextInt();
          		 sc.nextLine();
          		 List<Student> p6 = em.createQuery("from Student where marks > :marks").setParameter("marks", pId5).getResultList();
          		 if(p6 != null ) {  
          			 for(Student val:p6) {
          				 System.out.println(val);
          			 }
          		 } else {
          			 System.out.println("not found.");
          		 }
          		 break;
          	 case 8 :  
          		 System.out.println("enter Course for count student.");
          		 String fatchCourse= sc.nextLine();
          		 long p7 = (Long) em.createQuery("select count(s) from Student s where s.course = :course").setParameter("course", fatchCourse).getSingleResult();
          		 if(p7 > 0 ) {  
          				 System.out.println(p7);       			
          		 } else {
          			 System.out.println("not found.");
          		 }
          		 break;
          		 
          	 case 9 :  
          		 System.out.println("find the student with highest marks");
          		 Student p8 = em.createQuery("select s from Student s where s.marks = (select max(st.marks) from Student st)", Student.class).getSingleResult();
          		 if(p8 != null ) {  
          				 System.out.println(p8);       			
          		 } else {
          			 System.out.println("not found.");
          		 }
          		 break;
          	 case 10 :  
      			 System.out.println("enter admission year.");
          		 int pId6= sc.nextInt();
          		 sc.nextLine();          		 
          		 List<Student> p9 = em.createQuery("from Student where enrollmentYear > :enrollmentYear").setParameter("enrollmentYear", pId6).getResultList();
          		 if(p9 != null ) {  
          			 for(Student val:p9) {
          			      System.out.println(val);
          			 }
          		 } else {
          			 System.out.println("not found.");
          		 }
          		 break;
          	 case 11 :  
          		 List<Student> p10 = em.createQuery("select s from Student s order by s.marks desc ").getResultList();
          		 if(p10 != null ) {  
          			 for(Student val:p10) {
          				 System.out.println(val);
          			 }
          		 } else {
          			 System.out.println("not found.");
          		 }
          		 break;
          		
          	case 12 : 
          		em.close();
          		factory.close();
          		System.out.println("exit Successfully");
          		return ;
          		
          	default : System.out.println("you enter roungh case number");	


          	}           
          }        
      }
  }

