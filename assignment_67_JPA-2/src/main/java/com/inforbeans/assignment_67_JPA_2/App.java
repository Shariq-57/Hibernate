package com.inforbeans.assignment_67_JPA_2;

import java.sql.Date;
import java.util.Scanner;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class App 
{
    public static void main( String[] args )
    {
    	   System.out.println( "Hello Kk you make me Smile" );
           Scanner sc = new Scanner(System.in);
           EntityManagerFactory factory = Persistence.createEntityManagerFactory("MyUnit");
           EntityManager em = factory.createEntityManager();
           em.getTransaction().begin();
           
           while(true) {
           	System.out.println("1.Add a New Book (Create)\r\n"
           			+ "2.View Book Details by ID (Read)\r\n"     		
           			+ "3.Update Book Details (Update)\r\n"
           			+ "4.Delete a Book by ID (Delete)\r\n"
           			+ "");
           	System.out.println("enter choice");
           	int choice = sc.nextInt();
           	sc.nextLine();
           	switch(choice) {
           	case 1 :
           		System.out.println("enter title");
           		String title = sc.nextLine();
           		System.out.println("enter author");
           		String author = sc.nextLine();
           		System.out.println("enter price");
           		double price = sc.nextDouble();
           		System.out.println("enter publishedYear");
           		int publishedYear = sc.nextInt();
           		sc.nextLine();
           		
           		Book b = new Book();
           		b.setAuthor(author);
           		b.setPrice(price);
           		b.setPublishedYear(publishedYear);
           		b.setTitle(title);
           		
                   em.persist(b);
                   em.getTransaction().commit();
             
                        
               break;
               
           	case 2 : 
           		System.out.println("enter Book id.");
           		int pId = sc.nextInt();
           		sc.nextLine();

				Book p1 = em.find(Book.class, pId);
           		if (p1 != null) {
           			System.out.println(p1);
           		} else {
           			System.out.println("not found.");
           		}
           		break;
           	case 3 :
           		System.out.println("enter Book id for update details");
           		int pId1 = sc.nextInt();
           		sc.nextLine();
           		System.out.println("enter new Book title ");
           		String newTitle = sc.nextLine();
           		System.out.println("enter new Book price ");
           		double newPrice = sc.nextInt();
           		System.out.println("enter new Book publishedYear ");
           		int publishedYear1 = sc.nextInt();
           		sc.nextLine();

           		Book p2 = em.find(Book.class, pId1);
           		if(p2 != null) {
           			p2.setPrice(newPrice);
           			p2.setPublishedYear(publishedYear1);
           			p2.setTitle(newTitle);
           			em.merge(p2);
                    em.getTransaction().commit();
           			System.out.println("update successfully.");

           		} else {
           			System.out.println("not found.");
           		}
           		break;
           		
           	case 4 :
           		System.out.println("enter Book id for delete details");
           		int pId2 = sc.nextInt();
           		
           		Book pd = em.find(Book.class, pId2);
           		if(pd != null) {
           			em.remove(pd);
           		} else {
           			System.out.println("not found.");
           		}
           		break;
           	case 5 : 
           		em.close();
           		factory.close();
           		System.out.println("exit Successfully");
           		return ;
           		
           	default : System.out.println("you enter roungh case number");	


           	}           
           }        
       }
   }
