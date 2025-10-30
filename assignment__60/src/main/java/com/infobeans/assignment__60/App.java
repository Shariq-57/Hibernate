package com.infobeans.assignment__60;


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
        System.out.println( "Now you entered a new world Smile!!!" );
        Scanner sc = new Scanner(System.in);
        StandardServiceRegistry registry = new StandardServiceRegistryBuilder().configure("hibernate.cfg.xml").build();
        SessionFactory sessionFactory = new MetadataSources(registry).buildMetadata().buildSessionFactory();
        Session session = sessionFactory.openSession();
        
        while(true) {
        	System.out.println("1. Insert a new Student\r\n"
            		+ "2. Fetch member by ID\r\n"
            		+ "3. Fetch all member\r\n"
            		+ "4. Update member phoneNumber\r\n"
            		+ "5. Delete member by ID\r\n"
            		+ "6. Exit\r\n"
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
            	System.out.println("enter phone number");
            	int rollNumber = sc.nextInt();
            	System.out.println("enter yearOfStudy  type");
            	int yearOfStudy = sc.nextInt(); 
            	sc.nextLine();



                Transaction txc1 = session.beginTransaction();
                Student s = new Student();
                s.setName(name);
                s.setCourse(course);
                s.setEmail(email);
                s.setRollNumber(rollNumber);
                s.setYearOfStudy(yearOfStudy);
                session.persist(s);
                txc1.commit();              
                System.out.println("Employ	ee saved successfully!");  
                break;
            
            case 2 : 
            	System.out.println("rollNumber");
            	int fetchRollNo = sc.nextInt();
            	sc.nextLine();
            	
            	Student obj = session.get(Student.class, fetchRollNo);
            	if(obj != null) {
            		System.out.println(obj);
            	} else {
            		System.out.println("data nhi hai class me ");
            	}
	
            	break;
            	
            case 3 :
            	System.out.println("enter id");
            	int idForUpdate = sc.nextInt();
            	sc.nextLine();
            	System.out.println("enter new year of study");
            	int newYearOfStudy = sc.nextInt();
            	
            	Transaction txc3 = session.beginTransaction();
            	Student updateS = session.get(Student.class, idForUpdate);

            	if(updateS != null) {
            		updateS.setYearOfStudy(newYearOfStudy);
            		session.update(updateS);
            		txc3.commit();
                    System.out.println("year of study updated successfully!");               
            	} else {
            		System.out.println("year of study is not found .");
            	}
            	
            	break;
            	
            	
            case 4 :
            	System.out.println("enter id ");
            	int idForUpdate2 = sc.nextInt();
            	sc.nextLine();
            	System.out.println("enter new year of study");
            	int newYearOf_Study = sc.nextInt();
            	System.out.println("enter new rollNo");
            	int newRollNum = sc.nextInt();
            	
            	Transaction txc4 = session.beginTransaction();
            	Student updateS2 = session.get(Student.class, idForUpdate2);

            	if(updateS2 != null) {
            		updateS2.setYearOfStudy(newYearOf_Study);
            		updateS2.setRollNumber(newRollNum);
            		session.update(updateS2);
            		txc4.commit();
                    System.out.println("year of study updated successfully!");               
            	} else {
            		System.out.println("year of study is not found .");
            	}
 
            	break;
            	
            case 5 :
            	System.out.println("enter rollnumber for delete");
            	int rollNumForDelete = sc.nextInt();
            	sc.nextLine();
            	
            	Transaction txc5 = session.beginTransaction();
            	 Student deleteS = session.get(Student.class, rollNumForDelete);
            	
            	if(deleteS != null) {
            		session.delete(deleteS);
            		txc5.commit();
            	} else {
            		System.out.println("product is not exist");
            	}

            	break;
            	
            case 6 : 
            	System.out.println("exit successfully.");	
                session.close();
                sessionFactory.close();
                return;
             
            default : System.out.println("enter valid case .");     
            	
            }
        }         
    }
}
