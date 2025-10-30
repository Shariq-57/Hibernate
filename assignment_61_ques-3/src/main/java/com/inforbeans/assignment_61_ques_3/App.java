package com.inforbeans.assignment_61_ques_3;

import java.sql.Date;
import java.util.List;
import java.util.Scanner;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.SessionFactory;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
	
public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "now you entered a new world Smile!!!!" );
        Scanner sc = new Scanner(System.in);
        StandardServiceRegistry registry = new StandardServiceRegistryBuilder().configure("hibernate.cfg.xml").build();
        SessionFactory sessionFactory = new MetadataSources(registry).buildMetadata().buildSessionFactory();
        Session session = sessionFactory.openSession();
        
        while(true) {
        	System.out.println("1. Insert a new Member\r\n"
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
            	System.out.println("enter id");
            	int id = sc.nextInt();
            	sc.nextLine();
            	System.out.println("enter name");
            	String name = sc.nextLine();
            	System.out.println("enter email");
            	String email = sc.nextLine();
            	System.out.println("enter phone number");
            	int phoneNumber = sc.nextInt();
            	sc.nextLine();
            	System.out.println("enter membership type");
            	String membershipType = sc.nextLine(); 
            	System.out.print("Enter join date (yyyy-MM-dd): ");
            	String input = sc.nextLine();
            	Date joinDate = Date.valueOf(input);

                Transaction txc1 = session.beginTransaction();
                Member m = new Member(id, name, email, phoneNumber, membershipType, joinDate);
                session.persist(m);
                txc1.commit();
                
                System.out.println("Employ	ee saved successfully!");  
                break;
            
            case 2 : 
            	System.out.println("enter id");
            	int fetchById = sc.nextInt();
            	sc.nextLine();
            	List<Member> MemberObj = session.createQuery("from Member where memberId = :memberId", Member.class).setParameter("memberId",fetchById).list();
            	if(MemberObj != null) {
            		System.out.println(MemberObj);
            	}	
            	break;
            	
            case 3 :
            	List<Member> fetchAllMembers = session.createQuery("from Member", Member.class ).list();
            	if(fetchAllMembers != null && !fetchAllMembers.isEmpty()) {
            		for(Member val:fetchAllMembers) {
            			System.out.println(val);
            		}
            	} else {
            		System.out.println("data nhi hai ");
            	}
 
            	break;
            	
            case 4 :
            	System.out.println("enter id");
            	int updateById = sc.nextInt();
            	
            	System.out.println("enter new phone number");
            	int newPhoneNumber = sc.nextInt();
            	sc.nextLine();
        		Transaction txc4 = session.beginTransaction();

            	int updateM = session.createQuery("update Member set phoneNumber = : phoneNumber where memberId = :memberId").setParameter("phoneNumber", newPhoneNumber).setParameter("memberId", updateById).executeUpdate();
        		txc4.commit();          		
            	if(updateM > 0) {
        		System.out.println("Member Update successfully!");
            	} else {
            		System.out.println("data nhi hai ");
            	}

            	break;
            	
            case 5 :
            	System.out.println("enter id");
            	int deleteById = sc.nextInt();
        		Transaction txc5 = session.beginTransaction();

            	int deleteM = session.createQuery("delete from Member where memberId = :memberId").setParameter("memberId",deleteById).executeUpdate();
        		txc5.commit();

            	if(deleteM > 0) {        		
            		System.out.println("Member delete successfully!");
            	} else {
            		System.out.println("data nhi hai ");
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
