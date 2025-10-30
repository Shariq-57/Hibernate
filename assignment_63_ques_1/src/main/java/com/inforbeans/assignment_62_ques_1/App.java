package com.inforbeans.assignment_62_ques_1;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.query.Query;

public class App 
{
	  public static void main( String[] args )
	    {
	        System.out.println( "Now you entered a new world Smile!!!" );
	        Scanner sc = new Scanner(System.in);
	        StandardServiceRegistry registry = new StandardServiceRegistryBuilder().configure("hibernate.cfg.xml").build();
	        SessionFactory sessionFactory = new MetadataSources(registry).buildMetadata().buildSessionFactory();
	        Session session = sessionFactory.openSession();

	        
	        while(true) {
	        	System.out.println("1. Insert a new Student\r\n"
	            		+ "2. Fetch all Student\r\n"
	            		+ "3. Fetch students enrolled in \"Java\" course\r\n"
	            		+ "4. Fetch students whose feesPaid > 10000\r\n"
	            		+ "5. Update course of a student by ID\r\n"
	            		+ "6. Update status of students whose feesPaid < 5000 to \"DROPPED\"\r\n"
	            		+ "7. Sort students by feesPaid in descending order\r\n"
	            		+ "8. Count total students\r\n"
	            		+ "9. Delete a student by ID.\r\n"
	            		+ "10. Bulk delete students with status = \"DROPPED\"\r\n"
	            		+ "11.Fetch students whose names start with 'A' \r\n"
	            		+ "12.Fetch students whose age is between 20 and 30 \r\n"
	            		+ "13.Fetch students enrolled in \"Java\" or \"Python\" \r\n"
	            		+ "14.Find the student with highest feesPaid \r\n"
	            		+ "15.Calculate average feesPaid per course \r\n"
	            		+ "16. Exit\r\n"
	            		+ "enter choose option ");
	            int choice = sc.nextInt();
	            sc.nextLine();
	            switch(choice) {
	            case 1 : 
	            	System.out.println("enter name");
	            	String name = sc.nextLine();
	            	System.out.println("enter course");
	            	String course = sc.nextLine();
	            	System.out.println("enter email");
	            	String email = sc.nextLine();
	            	System.out.println("enter status");            	
	            	String status = sc.nextLine();
	            	System.out.println("enter age");
	            	int age = sc.nextInt();
	            	System.out.println("enter feesPaid");
	            	double feesPaid = sc.nextDouble();
	            	sc.nextLine();

	                Student s = new Student();
	                s.setName(name);
	                s.setCourse(course);
	                s.setEmail(email);
	                s.setStatus(status);
	                s.setFeesPaid(feesPaid);
	                s.setAge(age);
	                Transaction txc = session.beginTransaction();
	                session.persist(s);
	                txc.commit();              
	                System.out.println("Employ	ee saved successfully!");  
	                break;
	            
	            case 2 : 
	            	List<Student> list = session.createQuery("from Student", Student.class).getResultList();
	            	if(!list.isEmpty() ) {
		            	for(Student val:list) {
		            		System.out.println(val);
		            	}
	            	} else System.out.println("data is empty in the list");
         	
	            	break;
	            	
	            case 3 :
	            	List<Student> list2 = session.createQuery("from Student where course=:course", Student.class).setParameter("course", "java").getResultList();
	            	if(list2 != null ) {
		            	for(Student val:list2) {
		            		System.out.println(val);
		            	}
	            	} else System.out.println("data is empty in the list");
	            	
	            	break;
	            	
	            	
	            case 4 :
	               	List<Student> list3 = session.createQuery("from Student where feesPaid > 10000 ", Student.class).getResultList();
	            	if(list3 != null ) {
		            	for(Student val:list3) {
		            		System.out.println(val);
		            	}
	            	} else System.out.println("data is empty in the list");
	 
	            	break;
	            	
	            case 5 :
	            	System.out.println("enter id");
	            	int updatedId = sc.nextInt();
	            	sc.nextLine();
	            	System.out.println("enter new course");
	            	String newCourse = sc.nextLine();
	            	  Transaction tx = session.beginTransaction();
	               	int list4 = session.createQuery("update Student set course=:course where id=:id").setParameter("course", newCourse ).setParameter("id", updatedId).executeUpdate();
	               	tx.commit();
	            	if(list4 > 0 ) {
	            		System.out.println("update Successfully!!");
	            	} else System.out.println("data is empty in the list");
	            
	            	break;
	            	
	            case 6 :  
	            	  Transaction t1 = session.beginTransaction();
	               	int list5 = session.createQuery("update Student set status=:status where feesPaid<5000").setParameter("status", "DROPPED").executeUpdate();
	               	t1.commit();
	            	if(list5 > 0 ) {
	            		System.out.println("update Successfully!!");
	            	} else System.out.println("data is empty in the list");
	            
	            	break;
	            case 7 :            	
	            	List<Student> list6 = session.createQuery("from Student order by feesPaid desc", Student.class).getResultList();
	            	if(list6 != null ) {
	                	for(Student val:list6) {
		            		System.out.println(val);
		            	}
	            	} else System.out.println("data is empty in the list");
	            	
	            	break;
	            case 8 :            	
	            	long list7 = session.createQuery("select count(*) from Student ", Long.class).getSingleResult();
	            	if(list7 > 0 ) {
	            		System.out.println("total student count is : "+ list7);
	            	} else System.out.println("data is empty in the list");
	            	
	            	break;
	            case 9 : 
	            	System.out.println("enter deleted id");
	            	int deletedId = sc.nextInt();
	            	
	            	  Transaction tx2 = session.beginTransaction();
	            	int list8 = session.createQuery("delete from Student where id =:id").setParameter("id", deletedId).executeUpdate();
	            	tx2.commit();
	            	if(list8 > 0 ) {
	            		System.out.println("delete successfully : "+ list8);
	            	} else System.out.println("not fatch ");
	            	
	            	break;
	            case 10 : 
	            	System.out.println("Bulk delete students with status = \"DROPPED\"");
	            	
	            	Transaction tx3 = session.beginTransaction();
	            	int list9 = session.createQuery("delete from Student where status =:status").setParameter("status", "DROPPED").executeUpdate();
	            	tx3.commit();
	            	if(list9 > 0 ) {
	            		System.out.println("delete successfully : "+ list9);
	            	} else System.out.println("not fatch ");
	            	
	            	break;
	            case 11 : 
	            	System.out.println("Fetch students whose names start with 'A'");
	            	
	            	List<Student> list10 = session.createQuery("from Student where name like :pattern ", Student.class).setParameter("pattern", "A%").getResultList();
	            	if(list10 != null ) {
	                	for(Student val:list10) {
		            		System.out.println(val);
		            	}
	            	} else System.out.println("not fatch ");
	            	
	            	break;
	            case 12 : 
	            	System.out.println("Fetch students whose age is between 20 and 30");
	            	
	            	List<Student> list11 = session.createQuery("from Student where age between 20 and 30 ", Student.class).getResultList();
	            	if(list11 != null ) {
	            		for(Student val:list11) {
	            			System.out.println(val);
	            		}
	            	} else System.out.println("not fatch ");
	            	
	            	break;
	            case 13 : 
	            	System.out.println("Fetch students enrolled in \"Java\" or \"Python\"");
	            	
	            	List<Student> list12 = session.createQuery("from Student where course= :c1 or course=:c2 ", Student.class).setParameter("c1", "java").setParameter("c2", "python").getResultList();
	            	if(list12 != null ) {
	            		for(Student val:list12) {
	            			System.out.println(val);
	            		}
	            	} else System.out.println("not fatch ");
	            	
	            	break;
	            case 14 : 
	            	System.out.println("Find the student with highest feesPaid");
	            	
	            	double list13 = session.createQuery("select max(feesPaid) from Student ", double.class).getSingleResult();
	            	if(list13 > 0 ) {
	            		System.out.println(" highest  fees paid by " + list13);
	            	} else System.out.println("not fatch ");
	            	
	            	break;
	            case 15 : 
	            	System.out.println("Calculate average feesPaid per course");
	            	
	            	List<Object[]> list14 = session.createQuery("select course, avg(feesPaid) from Student group by course", Object[].class).getResultList();
	            	if(list14 != null ) {
	            		for(Object[] val:list14) {
	            			System.out.println("Course: " + val[0] + " | Avg FeesPaid: " + val[1]);
	            		}
	            	} else System.out.println("not fatch ");
	            	
	            	break;

	            case 16 : 
	            	System.out.println("exit successfully.");	
	                session.close();
	                sessionFactory.close();
	                return;
	             
	            default : System.out.println("enter valid case .");     
	            	
	            }
	        }         
	    }
	}
