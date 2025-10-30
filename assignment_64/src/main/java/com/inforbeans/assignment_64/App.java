package com.inforbeans.assignment_64;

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
        System.out.println( "now , you entered a new world the java world smile!!!" );
        
       Scanner sc = new Scanner(System.in);
        
        StandardServiceRegistry registry = new StandardServiceRegistryBuilder().configure("hibernate.cfg.xml").build();
        SessionFactory sessionFactory = new MetadataSources(registry).buildMetadata().buildSessionFactory();
        Session session = sessionFactory.openSession();

        while(true) {
        	System.out.println("1. Insert a new Student\r\n"
            		+ "2. Fetch all Student\r\n"
            		+ "3. update Author name and email\"Java\" course\r\n"
            		+ "4. update biography bioText and awards\"Java\" course\r\n"
            		+ "16. Exit\r\n"
            		+ "enter choose option ");
            int choice = sc.nextInt();
            sc.nextLine();
            switch(choice) {
            case 1 : 
            	System.out.println("enter Author bioText: ");
            	String bioText = sc.nextLine();
            	System.out.println("enter Author awards: ");
            	String awards = sc.nextLine();
            	System.out.println("enter Author name: ");
            	String name = sc.nextLine();
            	System.out.println("enter Author email: ");
            	String email = sc.nextLine();
            	
                Transaction tx = session.beginTransaction();
            	Biography biography = new Biography();
            	biography.setBioText(bioText);
            	biography.setAwards(awards);

            	Author a = new Author();
            	a.setName(name);
            	a.setEmail(email);
            	a.setBiography(biography);
            	session.persist(a);
            	tx.commit();

            	System.out.println("data set Successfully");	
            	break;

            	
            case 2 : 
            	List<Author> author = session.createQuery("from Author", Author.class).getResultList();
            	if(author.isEmpty()) {
            		System.out.println("data not fatch");
            	} else {
            		for(Author obj:author) {
            			System.out.println(obj);
            		}
            	}
            	break;
            	
            case 3 : 
            	System.out.println("enter Author id: ");
            	int updatedId = sc.nextInt();
            	sc.nextLine();
            	System.out.println("enter new Author name: ");
            	String updatedName = sc.nextLine();
            	System.out.println("enter new Author email: ");
            	String updatedEmail = sc.nextLine();
            	Author updateA = session.get(Author.class, updatedId);
                Transaction tx3 = session.beginTransaction();
            	updateA.setEmail(updatedEmail);
            	updateA.setName(updatedName);
            	session.persist(updateA);
            	tx3.commit();         	           	
            	break;
            	
            case 4 : 
            	System.out.println("enter Author id: ");
            	int updatedId1 = sc.nextInt();
            	sc.nextLine();
            	System.out.println("enter new Biography bioText: ");
            	String updatedbioText = sc.nextLine();
            	System.out.println("enter new Biography awards: ");
            	String updatedawards = sc.nextLine();
            	Author updateB = session.get(Author.class, updatedId1);
                Transaction tx4 = session.beginTransaction();
            	updateB.getBiography().setBioText(updatedbioText);
            	updateB.getBiography().setAwards(updatedawards);
            	session.persist(updateB);
            	tx4.commit();         	           	
            	break;
            	
            case 5 : 
            	System.out.println("enter Author id: ");
            	int updatedId2 = sc.nextInt();
            	sc.nextLine();

            	Author deleteA = session.get(Author.class, updatedId2);
                Transaction tx5 = session.beginTransaction();
            	session.remove(deleteA);
            	tx5.commit();         	           	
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
