package com.inforbeans.assignment_61_ques_2;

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
    	Scanner sc = new Scanner(System.in);
        System.out.println( "now you entered new world ." );
        
        StandardServiceRegistry registry = new StandardServiceRegistryBuilder().configure("hibernate.cfg.xml").build();
        SessionFactory sessionFatory = new MetadataSources(registry).buildMetadata().buildSessionFactory();
        Session session = sessionFatory.openSession();
        
        while(true) {
        	System.out.println("1. Insert a new Book\r\n"
            		+ "2. Fetch Book by ID\r\n"
            		+ "3. get all book\r\n"
            		+ "4. Update Book Quantity\r\n"
            		+ "5. Delete Book by ID\r\n"
            		+ "6. Exit\r\n"
            		+ "enter choose option ");
            int choice = sc.nextInt();
            sc.nextLine();
            switch(choice) {
            case 1 : 
            	System.out.println("enter id");
            	int id = sc.nextInt();
            	sc.nextLine();
            	System.out.println("enter title");
            	String title = sc.nextLine();
            	System.out.println("enter author");
            	String author = sc.nextLine();
            	System.out.println("enter genre");
            	String genre = sc.nextLine();
            	System.out.println("enter price");
            	Double price = sc.nextDouble();
            	sc.nextLine();
            	System.out.println("enter publishedYear ");
            	int publishedYear  = sc.nextInt();
            	System.out.println("enter quantity");
            	int quantity = sc.nextInt();
            	sc.nextLine();

            	Transaction txc1 = session.beginTransaction();
            	Book b = new Book(id, title, author, genre, price, publishedYear, quantity);
            	session.persist(b);
            	txc1.commit();
            	
            	System.out.println("data added successfully");
            	break;
            	
            case 2 : 
            	System.out.println("enter id");
            	int findById = sc.nextInt();
            	sc.nextLine();
            	
            	List<Book> obj = session.createQuery("from Book where bookId= :id", Book.class).setParameter("id", findById).list();
          
            	if(obj != null) {
            		System.out.println(obj);          	
            	} else {
            		System.out.println("data nhi hai class me");
            	}
            	break;
            	
            case 3 : 
            	List<Book> allBooks = session.createQuery("from Book", Book.class).list();
            	
            	if(allBooks != null && !allBooks.isEmpty()) {
            		for(Book val:allBooks) {
            			System.out.println(val);
            		}         	
            	} else {
            		System.out.println("data nhi hai class me");
            	}
                break;
                
            case 4 : 
            	System.out.println("enter id for updating price");
            	int updatePriceById = sc.nextInt();

            	System.out.println("enter new price");
            	Double newPrice = sc.nextDouble();
            	sc.nextLine();
            	Transaction txc4 = session.beginTransaction();

            	int isUpdate = session.createQuery("update Book set price = : newPrice where bookId = :bookId").setParameter("newPrice", newPrice).setParameter("bookId", updatePriceById).executeUpdate();
            	txc4.commit();
              	session.clear();
            	if(isUpdate >0) {
                	System.out.println("Quantity updated successfully!");   
            	} else {
            		System.out.println("product is not found .");
            	}
            	break;

            case 5 : 	
            	System.out.println("enter id for delete");
            	int deleteBookById = sc.nextInt();
            	sc.nextLine();
            	
            	Transaction txc5 = session.beginTransaction();
            	int query3 = session.createQuery("delete from Book where bookId= :id").setParameter("id", deleteBookById).executeUpdate();
        		txc5.commit();
            	if(query3 > 0) {
                  System.out.println("delete successfully");
            	} else {
            		System.out.println("someting heppend id not detected");
            	}
            break;
            
            case 6 : 
            	System.out.println("exit successfully.");	
                session.close();
                sessionFatory.close();
                return;
 
            default : 
            	System.out.println("enter valid case");

            } 
        }
    }
}

