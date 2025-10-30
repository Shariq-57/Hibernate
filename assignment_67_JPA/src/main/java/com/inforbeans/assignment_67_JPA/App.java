package com.inforbeans.assignment_67_JPA;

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
        	System.out.println("1.Add a New Patient (Create)\r\n"
        			+ "2.View Patient Details by ID (Read)\r\n"     		
        			+ "3.Update Patient Details (Update)\r\n"
        			+ "4.Delete a Patient by ID (Delete)\r\n"
        			+ "");
        	System.out.println("enter choice");
        	int choice = sc.nextInt();
        	sc.nextLine();
        	switch(choice) {
        	case 1 :
        		System.out.println("enter name");
        		String name = sc.nextLine();
        		System.out.println("enter age");
        		int age = sc.nextInt();
        		sc.nextLine();
        		System.out.println("enter disease");
        		String disease = sc.nextLine();
        		System.out.println("enter admissionDate");
        		String date = sc.nextLine();
        		Date admissionDate = Date.valueOf(date);

            Patient p = new Patient();
            p.setAge(age);
            p.setName(name);
            p.setDisease(disease);
            p.setAdmissionDate(admissionDate);
                em.persist(p);
                em.getTransaction().commit();
          
                     
            break;
            
        	case 2 : 
        		System.out.println("enter patient id.");
        		int pId = sc.nextInt();
        		Patient p1 = em.find(Patient.class, pId);
        		if (p1 != null) {
        			System.out.println(p1);
        		} else {
        			System.out.println("not found.");
        		}
        		
        	case 3 :
        		System.out.println("enter patient id for update details");
        		int pId1 = sc.nextInt();
        		sc.nextLine();
        		System.out.println("enter new patient name ");
        		String newName = sc.nextLine();
        		System.out.println("enter new patient age ");
        		int newAge = sc.nextInt();
        		sc.nextLine();
        		System.out.println("enter new patient date ");
        		String date1 = sc.nextLine();
        		Date admissionDate1 = Date.valueOf(date1);
        		
        		Patient p2 = em.find(Patient.class, pId1);
        		if(p2 != null) {
        			p2.setAge(newAge);
        			p2.setName(newName);
        			p2.setAdmissionDate(admissionDate1);
        		} else {
        			System.out.println("not found.");
        		}
        		break;
        		
        	case 4 :
        		System.out.println("enter patient id for delete details");
        		int pId2 = sc.nextInt();
        		
        		Patient pd = em.find(Patient.class, pId2);
        		if(pd != null) {
        			em.remove(pd);
        		} else {
        			System.out.println("not found.");
        		}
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
