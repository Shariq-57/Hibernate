package test.infobeans.ajaysir.JavaMachineTest;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

import jakarta.persistence.CascadeType;
import jakarta.persistence.OneToMany;

public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Hello Sir!" );
        Scanner sc = new Scanner(System.in);
        
        StandardServiceRegistry registry = new StandardServiceRegistryBuilder().configure("hibernate.cfg.xml").build();
        SessionFactory sessionFactory = new MetadataSources(registry).buildMetadata().buildSessionFactory();
        Session session = sessionFactory.openSession();
        
        while(true) {
        	System.out.println("1.Add a new Restaurant with multiple FoodItems\r\n"
        			+ "2.Add FoodItem to an existing Restaurant\r\n"
        			+ "3.View all Restaurants\r\n"
        			+ "4.View all FoodItems of a given Restaurant\r\n"
        			+ "5.Update Restaurant rating\r\n"
        			+ "6.Update FoodItem price\r\n"
        			+ "7.Delete a Restaurant (check cascade effect)\r\n"
        			+ "8.Delete a FoodItem\r\n"
        			+ "9.Find FoodItems by category\r\n"
        			+ "10.Find the average price of all FoodItems (use HQL aggregate function)\r\n"
        			+ "11.Exit");
        	System.out.println("enter choice : ");
        	int choice = sc.nextInt();
        	sc.nextLine();
        	switch(choice) {
        	case 1 :
        		Transaction ts =session.beginTransaction();
        		System.out.println("enter restaturant name");
        		String rName = sc.nextLine();
        		
        		System.out.println("enter restaturant location");
        		String location = sc.nextLine();
        		
        		System.out.println("enter restaturant rating");
        		int rating = sc.nextInt();
        		
        		System.out.println("enter restaturant contactNumber");
        		Long contactNumber = sc.nextLong();
        		sc.nextLine();
        		
        		Restaurant r = new Restaurant();
        		r.setContactNumber(contactNumber);
        		r.setLocation(location);
        		r.setName(rName);
        		r.setRating(rating);
        		
        		System.out.println("enter number of foodItem you want . - ");
        		int f = sc.nextInt();
        		sc.nextLine();
        		for(int i=0; i<f; i++) {
        			System.out.println("enter foodItem name");
            		String fName = sc.nextLine();
            		
            		System.out.println("enter item price");
            		double price = sc.nextDouble();
            		sc.nextLine();
            		
            		System.out.println("enter food category");
            		String category = sc.nextLine();
            		
            		System.out.println("enter food is available");
            		boolean available = sc.nextBoolean();
            		sc.nextLine();
            		
            		FoodItem ft = new FoodItem();
            		ft.setAvailable(available);
            		ft.setCategory(category);
            		ft.setName(fName);
            		ft.setPrice(price);
            		ft.setRestaurant(r);
            		r.getFoodItem().add(ft);  
            		
        		}
        		session.persist(r);
        		ts.commit();

        		break;
        		
        	case 2 : 
        		Transaction ts1 =session.beginTransaction();
        		System.out.println("enter restourent id :");
        		int rId = sc.nextInt();
        		sc.nextLine();
        		
        		Restaurant r1 = session.get(Restaurant.class, rId);
        		if(r1 != null) {
        			System.out.println("enter foodItem name");
            		String fName = sc.nextLine();
            		
            		System.out.println("enter item price");
            		double price = sc.nextDouble();
            		sc.nextLine();
            		
            		System.out.println("enter food category");
            		String category = sc.nextLine();
            		
            		System.out.println("enter food is available");
            		boolean available = sc.nextBoolean();
            		sc.nextLine();
            		
            		FoodItem fi = new FoodItem();
            		fi.setAvailable(available);
            		fi.setCategory(category);
            		fi.setName(fName);
            		fi.setPrice(price);
            		fi.setRestaurant(r1);
            		r1.getFoodItem().add(fi);
            		session.merge(r1);
            		ts1.commit();
            		System.out.println("item add successfully");
        		} else System.out.println("not found ");
        		
        		break;
        		
        	case 3 : 
        		List<Restaurant> r2 = session.createQuery("from Restaurant ", Restaurant.class).getResultList();
        		if(r2 != null) {
        			for(Restaurant val:r2) {
        				System.out.println(val);
        			}
        		} else System.out.println("not found");
        		
        		break;
        		
        	case 4 : 
        		System.out.println("enter restourent id :");
        		int rId1 = sc.nextInt();
        		sc.nextLine();
        		List<Restaurant> fi = session.createQuery("from Restaurant where id = :id ", Restaurant.class).setParameter("id", rId1).getResultList();
        		if(fi != null) {
        			for(Restaurant val:fi) {
        				for(FoodItem val1: val.getFoodItem()) {
        					System.out.println(val1);
        				}
        			}
        		} else System.out.println("not found");
        		
        		break;
        		
        	case 5 :
        		Transaction ts2 =session.beginTransaction();
        		System.out.println("enter restourent id :");
        		int rId2 = sc.nextInt();
        		sc.nextLine();
        		Restaurant r3 = session.get(Restaurant.class, rId2);
        		
        		if(r3 != null) {
        			System.out.println("enter new rating : ");
        			int newRating = sc.nextInt();
        			sc.nextLine();
        			r3.setRating(newRating);
        			session.merge(r3);
        			ts2.commit();
        		} else System.out.println("not found");
        		
        		break;
        		
        	case 6 : 
        		Transaction ts3 =session.beginTransaction();
        		System.out.println("enter fooditem id :");
        		int rId3 = sc.nextInt();
        		sc.nextLine();
        		FoodItem fi1 = session.get(FoodItem.class, rId3);
        		if(fi1 != null) {
        			System.out.println("enter new price");
        			double newPrice = sc.nextDouble();
            		sc.nextLine();
            		
            		fi1.setPrice(newPrice);
            		session.merge(fi1);
            		ts3.commit();      			
        		} else System.out.println("not found");
        		break;
        		
        	case 7 : 
        		Transaction ts4 =session.beginTransaction();
        		System.out.println("enter restaurent id :");
        		int rId4 = sc.nextInt();
        		sc.nextLine();
        		Restaurant r4 = session.get(Restaurant.class, rId4);
        		if(r4 != null) {
        			session.remove(r4);
        			ts4.commit();
        		} else System.out.println("not found");
        		
        		break;
        		
        	case 8 : 
        		Transaction ts5 =session.beginTransaction();
        		System.out.println("enter fooditem id :");
        		int rId5 = sc.nextInt();
        		sc.nextLine();
        		FoodItem fi2 = session.get(FoodItem.class, rId5);
        		if(fi2 != null) {         		
            		session.remove(fi2);
            		ts5.commit();      			
        		} else System.out.println("not found");
        		break ;
        		
        	case 9 :
        		System.out.println("enter catagry for find fooditem: ");
        		String catagry = sc.nextLine();
        		
        		List<FoodItem> fi3 = session.createQuery("from FoodItem where category = : category", FoodItem.class).setParameter("category", catagry).getResultList();
        		if(fi3 != null) {
        			for(FoodItem val:fi3) {
        				System.out.println(val);
        			}
        		} else System.out.println("not found");
        		break;
        		
        	case 10 : 
        		double fi4 = (double) session.createQuery(" select avg(fi.price) from FoodItem fi ", Double.class).getSingleResult();
        		if(fi4 > 0) {
        			System.out.println(fi4);
        		} else System.out.println("not found");
        		break;
        		
        	case 11 : 
        		sessionFactory.close();
        		session.close();
        		System.out.println("return successfully");
        		return;
        		
        		default : System.out.println("you enter roungh choice ");
        		break;    		
        	}
        }
        
       
        
    }
}
