package com.inforbeans.assignment_61_ques_1;

import org.hibernate.SessionFactory;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.query.Query;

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
            	System.out.println("enter name ");
           	    String fatchbyName = sc.nextLine();
    //          List<Product> list1  = session.createQuery("from Product where name = :abc").setParameter("abc", fatchbyName).getResultList();

            	Query query = session.createQuery("from Product where name = :abc");
            	query.setParameter("abc", fatchbyName);
            	List<Product> list1 = query.getResultList();
                
            	if(list1 != null) {
        		System.out.println(list1);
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
            	System.out.println("enter new price");
            	int price1 = sc.nextInt();

            	Transaction tx = session.beginTransaction();

            	int rows = session.createQuery("update Product set quantity = :newQuantity, price = :price where id = :id").setParameter("price", price1).setParameter("newQuantity", newQuantity).setParameter("id", idForUpdate).executeUpdate(); 
            	tx.commit();
              	session.clear();
            	if(rows > 0) {
            	    System.out.println("Quantity updated successfully!");
            	} else {
            	    System.out.println("Product not found.");
            	}

            	break;
            	
            case 4 :
            	System.out.println("Enter id for delete that product");
            	int idForDelete = sc.nextInt();

            	Transaction tx1 = session.beginTransaction();

            	int rows1 = session.createQuery("delete from Product where id = :id").setParameter("id", idForDelete).executeUpdate();
            	tx1.commit();

            	if (rows1 > 0) {
            	    System.out.println("Product deleted successfully!");
            	} else {
            	    System.out.println("Product does not exist.");
            	}

            	break;
            	
            case 6 :
            	System.out.println("you get secretly all data");

            	Transaction tx6 = session.beginTransaction();

            	List<Product> list = session.createQuery("from Product ", Product.class).list();
            	
            	
            	tx6.commit();
            	if(list != null) {
                    for(Product val:list) {
                    	System.out.println(val);
                    } 
            	} else {
                    	System.out.println("data nhi hai yr");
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
