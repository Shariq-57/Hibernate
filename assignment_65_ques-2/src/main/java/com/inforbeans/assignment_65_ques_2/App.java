package com.inforbeans.assignment_65_ques_2;

import java.sql.Date;
import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;


/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
    	 Scanner sc = new Scanner(System.in);

         System.out.println( "Hello World!" );
         StandardServiceRegistry registry = new StandardServiceRegistryBuilder().configure("hibernate.cfg.xml").build();
         SessionFactory sessionFactory = new MetadataSources(registry).buildMetadata().buildSessionFactory();
         Session session = sessionFactory.openSession();
         
         System.out.println("welcome kk");
         while(true) {
         	System.out.println("1.Add Citizen with Passport\r\n"        	
         			+ "2.View All Citizens with Passport Details\r\n"
         			+ "5.Display all citizens with their passport number and issue date.\r\n"
         			+ "6.Format:\r\n"
         			+ "Citizen: Ramesh | Age: 30 | Passport: P12345 | IssueDate: 2021-10-10\r\n"
         			+ "7.Update Citizen Age by Citizen ID\r\n"
         			+ "8.Update the age of a citizen by entering their ID.\r\n"
         			+ "9.Update Passport Issue Date by Passport Number\r\n"
         			+ "10.Update the issue date of a passport by entering its number.\r\n"
         			+ "11.Delete Citizen by ID (Cascade Delete Passport)\r\n"
         			+ "12.Deleting a citizen should also delete the linked passport.\r\n"
         			+ "13.Delete Passport by Passport Number\r\n"
         			+ "14.If you delete a passport, the linked citizen should not be deleted (remove association carefully).\r\n"
         			+ "15.HQL Query – Find Citizen by Passport Number\r\n"
         			+ "16.Using HQL, fetch the citizen who owns a given passport number.\r\n"
         			+ "17.HQL Query – Find Passport by Citizen Name\r\n"
         			+ "18.Using HQL, fetch passport details by citizen name.\r\n"
         			+ "19.HQL Query – List All Citizens Older than 25\r\n"
         			+ "20.Display names of citizens whose age > 25.\r\n"
         			+ "21.HQL Query – List All Passports Issued After 2020\r\n"
         			+ "22.Display passport numbers issued after the year 2020.");
         
         int choice = sc.nextInt();
         sc.nextLine();
         switch(choice) {
         case 1 : 
         	Transaction t1=session.beginTransaction();
         	System.out.println("enter passport Number and issued date respectivly");
         	String PassportNumber = sc.nextLine();
                 	
         	String date =  sc.nextLine();
         	Date issuDate = Date.valueOf(date);
         	
         	Passport p = new Passport();
         	p.setPasportId(PassportNumber);
         	p.setIssuedDate(issuDate);
         	
         	System.out.println("enter citizen id and name and age respectivly");
         	int citizenId = sc.nextInt();
         	sc.nextLine();
         	String name = sc.nextLine();
         	int age = sc.nextInt();
         	sc.nextLine();
         	
         	Citizen c = new Citizen();
         	c.setAge(age);
         	c.setName(name);
         	c.setPassport(p);
         	p.setCitizen(c);
         	
         	session.persist(c);
         	t1.commit();
         
         	break;
         	
         case 2 : 
        	 
         
         	break;
         case 3 : 
         	Transaction t2=session.beginTransaction();
         
             break;
             
         case 4 : 
         	Transaction t3=session.beginTransaction();


             break;
             
         case 5 :
         	System.out.println("enter employee department: ");
         	String depat = sc.nextLine();



             break;
        
         case 6 :
         	System.out.println("enter employee name: ");
         	String Ename = sc.nextLine();



             break;
             
         case 0 :
         	session.close();
         	sessionFactory.close();
         	return ;
         	
         default : 	System.out.println("enter right choice");
          }
       }  
     }
 }
