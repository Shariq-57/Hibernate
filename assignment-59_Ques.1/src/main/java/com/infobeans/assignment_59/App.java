package com.infobeans.assignment_59;


import org.hibernate.SessionFactory;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

public class App 
{
    public static void main( String[] args ) {
        System.out.println( "enter in new world" );
        Scanner sc = new Scanner(System.in);
        StandardServiceRegistry registry = new StandardServiceRegistryBuilder().configure("hibernate.cfg.xml").build();
        SessionFactory sessionFactory = new MetadataSources(registry).buildMetadata().buildSessionFactory();
        Session session = sessionFactory.openSession();
        
        while(true) {
        	System.out.println("1. Insert a new Product\r\n"
            		+ "2. Fetch Product by ID\r\n"
            		+ "3. Update Product Quantity\r\n"
            		+ "4. Delete Product by ID\r\n"
            		+ "5. Exit\r\n"
            		+ "enter choose option ");
            int choice = sc.nextInt();
            sc.nextLine();
            switch(choice) {
            case 1 : 
            	System.out.println("enter id");
            	int id = sc.nextInt();
            	sc.nextLine();
            	System.out.println("enter name");
            	String name = sc.nextLine();
            	System.out.println("enter category");
            	String category = sc.nextLine();
            	System.out.println("enter price");
            	Double price = sc.nextDouble();
            	System.out.println("enter quantity");
            	int quantity = sc.nextInt();
            	sc.nextLine();
         	
                Transaction txc1 = session.beginTransaction();
                Product p = new Product(id, name, category, price, quantity);
                session.persist(p);
                txc1.commit();
                
                System.out.println("Employee saved successfully!");  
                break;
            
            case 2 : 
            	System.out.println("enter id");
            	int fetchId = sc.nextInt();
            	sc.nextLine();
            	
            	Product obj = session.get(Product.class, fetchId);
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
            	System.out.println("enter new quantity");
            	int newQuantity = sc.nextInt();
            	
            	Transaction txc3 = session.beginTransaction();
            	Product updateP = session.get(Product.class, idForUpdate);

            	if(updateP != null) {
            		updateP.setQuantity(newQuantity);
            		session.merge(updateP);
            		txc3.commit();
                    System.out.println("Quantity updated successfully!");               
            	} else {
            		System.out.println("product is not found .");
            	}
            	break;
            	
            case 4 :
            	System.out.println("enter id for delete that product");
            	int idForDelete = sc.nextInt();
            	sc.nextLine();
            	
            	Transaction txc4 = session.beginTransaction();
            	Product deleteP = session.get(Product.class, idForDelete);
            	
            	if(deleteP != null) {
            		session.remove(deleteP);
            		txc4.commit();
            	} else {
            		System.out.println("product is not exist");
            	}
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
