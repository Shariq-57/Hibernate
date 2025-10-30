package com.inforbeans.assignment_64_ques_2;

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
        System.out.println( "now you entered in java world so keep smiling!!" );
        
       Scanner sc = new Scanner(System.in);
        
        StandardServiceRegistry registry = new StandardServiceRegistryBuilder().configure("hibernate.cfg.xml").build();
        SessionFactory sessionFactory = new MetadataSources(registry).buildMetadata().buildSessionFactory();
        Session session = sessionFactory.openSession();

        while(true) {
        	System.out.println("1. Insert a new Employee\r\n"
            		+ "2. Fetch all Employee\r\n"
            		+ "3. update Employee name parking spotNumber\r\n"
            		+ "4. delete employee course\r\n"
            		+ "5. Exit\r\n"
            		+ "enter choose option ");
            int choice = sc.nextInt();
            sc.nextLine();
            switch(choice) {
            case 1 : 
            	System.out.println("enter Employee location: ");
            	String location = sc.nextLine();
            	System.out.println("enter spotNumber : ");
            	String spotNumber = sc.nextLine();
            	System.out.println("enter Employee name: ");
            	String name = sc.nextLine();
            	System.out.println("enter department : ");
            	String department = sc.nextLine();
            	
                Transaction tx = session.beginTransaction();
            	Parking parking = new Parking();
            	parking.setLocation(location);
            	parking.setSpot_number(spotNumber);

            	Employee e = new Employee();
            	e.setName(name);
            	e.setDepartment(department);
            	e.setParking(parking);

            	session.persist(e);
            	tx.commit();

            	System.out.println("data set Successfully");	
            	break;

            	
            case 2 : 
            	List<Employee> employee = session.createQuery("from Employee", Employee.class).getResultList();
            	if(employee.isEmpty()) {
            		System.out.println("data not fatch");
            	} else {
            		for(Employee obj:employee) {
            			System.out.println(obj);
            		}
            	}
            	break;
            	
            case 3 : 
            	System.out.println("enter Employee id: ");
            	int updatedId = sc.nextInt();
            	sc.nextLine();
            	System.out.println("enter new Employee name: ");
            	String updatedName = sc.nextLine();
            	System.out.println("enter new parking spotNumber: ");
            	String spotNumber1 = sc.nextLine();
            	
            	Employee updateA = session.get(Employee.class, updatedId);
                Transaction tx3 = session.beginTransaction();
            	updateA.setName(updatedName);
            	updateA.getParking().setSpot_number(spotNumber1);
            	tx3.commit();         	           	
            	break;
            	
            case 4 : 
             	System.out.println("enter Employee id: ");
            	int updatedId2 = sc.nextInt();
            	sc.nextLine();

            	Employee deleteA = session.get(Employee.class, updatedId2);
                Transaction tx5 = session.beginTransaction();
            	session.remove(deleteA);
            	tx5.commit();         	           	
            	break;
            	
            case 5 : 
            	System.out.println("exit successfully.");	
                session.close();
                sessionFactory.close();
                return;
             
            default : System.out.println("enter valid case .");     
            	
            }
        }
        
    }
}
