package com.inforbeans.Assignment_65_ques_1;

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

        System.out.println( "Hello World!" );
        StandardServiceRegistry registry = new StandardServiceRegistryBuilder().configure("hibernate.cfg.xml").build();
        SessionFactory sessionFactory = new MetadataSources(registry).buildMetadata().buildSessionFactory();
        Session session = sessionFactory.openSession();
        
        System.out.println("welcome kk");
        while(true) {
        	System.out.println("1. Add Employee with Address\r\n"
        			+ "2. View All Employees\r\n"
        			+ "3. Update Employee Department\r\n"
        			+ "4. Delete Employee\r\n"
        			+ "5. Find Employee by City (HQL)\r\n"
        			+ "6. Find Address by Employee Name (HQL)\r\n"
        			+ "0. Exit\r\n"
        			+ "");
        
        int choice = sc.nextInt();
        sc.nextLine();
        switch(choice) {
        case 1 : 
        	Transaction t1=session.beginTransaction();
        	System.out.println("enter employee id: ");
        	int impId = sc.nextInt();
        	sc.nextLine();
        	System.out.println("enter Employee name: ");
        	String name = sc.nextLine();
        	System.out.println("enter Employee department : ");
        	String department = sc.nextLine();
        	
        	System.out.println("enter Address id: ");
        	int addId = sc.nextInt();
        			sc.nextLine();
        	
        	System.out.println("enter address");
        	String address = sc.nextLine();
        	
        	Address a = new Address();     	
        	a.setAddress(address);
        	a.setId(addId);
        	
        	Employee e = new Employee();
        	
        	e.setId(impId);
        	e.setName(name);
        	e.setDepartment(department);
        	e.setAddress(a);
        	a.setEmployee(e);
        	session.persist(e);
        	t1.commit();
        	session.clear();
        	break;
        	
        case 2 : 
        	List<Employee> empList = session.createQuery("from Employee", Employee.class).getResultList();
        	if(empList != null) {
        		for(Employee val:empList) {
        			System.out.println(val +" "+ val.getAddress());
        		}
        	} else {
        		System.out.println("employee not found");
        	}
        	break;
        case 3 : 
        	Transaction t2=session.beginTransaction();
        	System.out.println("enter employee id: ");
        	int impIdforUpadte = sc.nextInt();
        	sc.nextLine();
        	System.out.println("enter employee new department: ");
            String newDepartment = sc.nextLine();
            
            Employee emp = session.get(Employee.class, impIdforUpadte);
            emp.setDepartment(newDepartment);
            session.merge(emp);
            t2.commit();
            session.clear();
            break;
            
        case 4 : 
        	Transaction t3=session.beginTransaction();
        	System.out.println("enter employee id: ");
        	int impIdforDelete = sc.nextInt();
        	sc.nextLine();
            Employee empD = session.get(Employee.class, impIdforDelete);
            session.remove(empD);
            t3.commit();
            session.clear();
            break;
            
        case 5 :
        	System.out.println("enter employee department: ");
        	String depat = sc.nextLine();

        	List<Employee> empListByDepat = session.createQuery("from Employee where department = : department", Employee.class).setParameter("department", depat).getResultList();
            if(empListByDepat != null) {
            	for(Employee val:empListByDepat) {
            		System.out.println(val);
            	}
            } else {
            	System.out.println("not found !");
            }
            break;
       
        case 6 :
        	System.out.println("enter employee name: ");
        	String Ename = sc.nextLine();

        	List<Employee> empListByName = session.createQuery("from Employee where name = : name", Employee.class).setParameter("name", Ename).getResultList();
            if(empListByName != null) {
            	for(Employee val:empListByName) {
            		System.out.println(val);
            	}
            } else {
            	System.out.println("not found !");
            }
            break;
            
        case 0 :
        	session.close();
        	sessionFactory.close();
        	return ;
        	
        default : 	System.out.println("enter right choice");
         }
      }  
    }
}
