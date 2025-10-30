package com.inforbeans.assignment_67_JPA_3;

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
       
       while(true) {
       	System.out.println("1.Add a New Vehicle (Create)\r\n"
       			+ "2.View Vehicle Details by ID (Read)\r\n"     		
       			+ "3.Update Vehicle Details (Update)\r\n"
       			+ "4.Delete a Vehicle by ID (Delete)\r\n"
       			+ "");
       	System.out.println("enter choice");
       	int choice = sc.nextInt();
       	sc.nextLine();
       	switch(choice) {
       	case 1 :
            em.getTransaction().begin();

       		System.out.println("enter brand");
       		String brand = sc.nextLine();
       		System.out.println("enter model");
       		String model = sc.nextLine();
       		System.out.println("enter price");
       		double price = sc.nextDouble();
       		sc.nextLine();
       		System.out.println("enter type");
       		String type = sc.nextLine();
       		
       		Vehicle b = new Vehicle();
       		b.setBrand(brand);
       		b.setPrice(price);
       		b.setModel(model);
       		b.setType(type);
       		
               em.persist(b);
               em.getTransaction().commit();
                          
           break;
           
       	case 2 : 
       		System.out.println("enter Vehicle id.");
       		int pId = sc.nextInt();
       		sc.nextLine();

			Vehicle p1 = em.find(Vehicle.class, pId);
       		if (p1 != null) {
       			System.out.println(p1);
       		} else {
       			System.out.println("not found.");
       		 em.getTransaction().rollback();
       		}
       		break;
       	case 3 :
       		em.getTransaction().begin();
       		System.out.println("enter Vehicle id for update details");
       		int pId1 = sc.nextInt();
       		sc.nextLine();
       		System.out.println("enter new Vehicle brand ");
       		String newBrand = sc.nextLine();
       		System.out.println("enter new Vehicle price ");
       		double newPrice = sc.nextInt();
       		sc.nextLine();
       		System.out.println("enter new Vehicle model ");
       		String newModel = sc.nextLine();
       		System.out.println("enter new Vehicle type ");
       		String newType = sc.nextLine();

       		Vehicle p2 = em.find(Vehicle.class, pId1);
       		if(p2 != null) {
       			p2.setPrice(newPrice);
       			p2.setBrand(newBrand);
       			p2.setModel(newModel);
       			p2.setType(newType);
       			em.merge(p2);
                em.getTransaction().commit();
       			System.out.println("update successfully.");

       		} else {
       			System.out.println("not found.");
       		 em.getTransaction().rollback();
       		}
       		break;
       		
       	case 4 :
       		em.getTransaction().begin();
       		System.out.println("enter Vehicle id for delete details");
       		int pId2 = sc.nextInt();
       		
       		Vehicle pd = em.find(Vehicle.class, pId2);
       		if(pd != null) {
       			em.remove(pd);
       		} else {
       			System.out.println("not found.");
       		 em.getTransaction().rollback();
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
