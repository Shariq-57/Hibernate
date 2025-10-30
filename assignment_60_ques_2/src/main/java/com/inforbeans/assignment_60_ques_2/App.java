package com.inforbeans.assignment_60_ques_2;

import java.sql.Date;
import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.query.Query;

public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Now you entered a new world Smile!!!" );
        Scanner sc = new Scanner(System.in);
        StandardServiceRegistry registry = new StandardServiceRegistryBuilder().configure("hibernate.cfg.xml").build();
        SessionFactory sessionFactory = new MetadataSources(registry).buildMetadata().buildSessionFactory();
        Session session = sessionFactory.openSession();
        
        while(true) {
        	System.out.println("1. Insert a new Employee\r\n"
            		+ "2. Fetch member by ID\r\n"
            		+ "3. Fetch all Employee\r\n"
            		+ "4. Update member phoneNumber\r\n"
            		+ "5. Delete member by ID\r\n"
            		+ "6. Exit\r\n"
            		+ "enter choose option ");
            int choice = sc.nextInt();
            sc.nextLine();
            switch(choice) {
            case 1 : 
            	System.out.println("enter name");
            	String name = sc.nextLine();
            	System.out.println("enter department");
            	String department = sc.nextLine();
            	System.out.println("enterstatus");
            	String status = sc.nextLine();
            	System.out.println("enter joiningDate");
            	String date = sc.nextLine();
            	Date joiningDate = Date.valueOf(date);
            	System.out.println("enter salary");
            	double salary = sc.nextDouble();
            	System.out.println("enter EmployeeId");
            	int EmployeeId = sc.nextInt();
            	System.out.println("enter EmployeeCode");
            	int EmployeeCode = sc.nextInt(); 
            	sc.nextLine();

                Transaction txc1 = session.beginTransaction();
                Employee s = new Employee();
                s.setName(name);
                s.setDepartment(department);
                s.setEmployeeCode(EmployeeCode);
                s.setJoiningDate(joiningDate);
                s.setSalary(salary);
                s.setStatus(status);

                session.persist(s);
                txc1.commit();              
                System.out.println("Employ	ee saved successfully!");  
                break;
            
            case 2 : 
            	System.out.println("enter id");
            	Query query = session.createQuery("from Employee", Employee.class);
                List<Employee> listE = query.getResultList();
                if(listE !=null) {
                	for(Employee val:listE) {
                		System.out.println(val);
                	}
                } else {
                	System.out.println("database is empty");
                }
	
            	break;
            	
            case 3 :
            	System.out.println("enter id for fatch data");
            	int findById = sc.nextInt();
            	sc.nextLine();
            	
            	Employee ObjById = session.get(Employee.class, findById);
            	if(ObjById != null) {
            		System.out.println(ObjById);          	
            	} else {
            		System.out.println("employee nhi hai");
            	}
            	
            	break;            	
            	
            case 4 :
            	System.out.println("enter id for salary update");
            	int updateSalaryById = sc.nextInt();

            	System.out.println("enter new salary");
            	Double newSalary = sc.nextDouble();
            	sc.nextLine();
            	
            	Employee updateB = session.get(Employee.class, updateSalaryById);
            	if(updateB != null) {
                	Transaction txc4 = session.beginTransaction();
                	updateB.setSalary(newSalary);
                	txc4.commit();
                	System.out.println("Quantity updated successfully!");   
            	} else {
            		System.out.println("product is not found .");
            	}
     
            	break;
            	
            case 5 :
            	System.out.println("enter id for deactivate status");
            	int idE = sc.nextInt();
            	sc.nextLine();

            	Employee updateE = session.get(Employee.class, idE);
            	if(updateE!= null) {
                	Transaction txc4 = session.beginTransaction();
                	updateE.setStatus("Deactivate");
                	txc4.commit();
                	System.out.println("Quantity updated successfully!");   
            	} else {
            		System.out.println("product is not found .");
            	}
     
            	break;
            	
            case 6 : 	
            	System.out.println("enter id for delete employee");
            	int deleteEById = sc.nextInt();
            	sc.nextLine();
            	
            	Transaction txc5 = session.beginTransaction();
            	Employee deleteB = session.get(Employee.class, deleteEById);
            	
            	if(deleteB != null) {
            		session.remove(deleteB);
            		txc5.commit();
            	}
            break;
            	
            case 7 : 
            	System.out.println("exit successfully.");	
                session.close();
                sessionFactory.close();
                return;
             
            default : System.out.println("enter valid case .");                	
            }
        }         
    }
}
