	package com.infobeans.assignment_60;
	
	import java.sql.Date;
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
	            	
	            	Member MemberObj = session.get(Member.class, fetchById);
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
	            	
	            	Member updateM = session.get(Member.class, updateById);
	            	if(updateM != null) {
	            		Transaction txc4 = session.beginTransaction();
	            		updateM.setPhoneNumber(newPhoneNumber);
	            		txc4.commit();
	            		
	            		System.out.println("Member Update successfully!");
	            	} else {
	            		System.out.println("data nhi hai ");
	            	}
	
	            	break;
	            	
	            case 5 :
	            	System.out.println("enter id");
	            	int deleteById = sc.nextInt();
	            	
	            	Member deleteM = session.get(Member.class, deleteById);
	            	if(deleteM != null) {
	            		Transaction txc4 = session.beginTransaction();
	            		session.delete(deleteM);
	            		txc4.commit();
	            		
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
