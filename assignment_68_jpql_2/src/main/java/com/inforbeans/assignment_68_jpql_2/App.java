package com.inforbeans.assignment_68_jpql_2;

import java.util.List;
import java.util.Scanner;


import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class App 
{
    public static void main( String[] args )
    {
      	Scanner sc = new Scanner(System.in);
        System.out.println( "Hello World!" );
        
          EntityManagerFactory factory = Persistence.createEntityManagerFactory("MyUnit");
          EntityManager em = factory.createEntityManager();
          
          while(true) {
        	  System.out.println("1.Insert a new Employee record.\r\n"
        	  		+ "2.Display all Employees.\r\n"
        	  		+ "3.Find Employee by ID.\r\n"
        	  		+ "4.Search Employees by Department name (partial match).\r\n"
        	  		+ "5.Update Employee Salary by ID.\r\n"
        	  		+ "6.Delete Employee by ID.\r\n"
        	  		+ "7.Find all Employees with Salary greater than a given amount.\r\n"
        	  		+ "8.Count the number of Employees in a specific Department.\r\n"
        	  		+ "9.Find the Employee with the highest salary.\r\n"
        	  		+ "10.Find the Employee with the lowest salary.\r\n"
        	  		+ "11.Display Employees who joined after a given year.\r\n"
        	  		+ "12.Display Employees ordered by Salary (descending).\r\n"
        	  		+ "13.Find the average salary of Employees in each Department.\r\n"
        	  		+ "14.Find total salary expense of the company.\r\n"
        	  		+ "15.Increase salary by 10% for all Employees in a given Department.\r\n"
        	  		+ "16.Delete all Employees with salary less than a given value.\r\n"
        	  		+ "17.Find Employees whose names start with a particular letter.\r\n"
        	  		+ "18.Find distinct Departments available in the Employee table.\r\n"
        	  		+ "19.Display Employees grouped by Department with count of Employees in each.\r\n"
        	  		+ "20.Find Employees who joined in the earliest year (minimum joiningYear)."
        	  		+ "21..Exit");
          	System.out.println("enter choice");
          	int choice = sc.nextInt();
          	sc.nextLine();
          	switch(choice) {
          	case 1 :
          	   em.getTransaction().begin();
          		System.out.println("enter name");
          		String name = sc.nextLine();
          		System.out.println("enter department");
          		String department = sc.nextLine();
          		System.out.println("enter designation");
          		String designation = sc.nextLine();
          		System.out.println("enter salary");
          		double salary = sc.nextDouble();
          		System.out.println("enter joiningYear");
          		int joiningYear = sc.nextInt();
          	    sc.nextLine();

                Employee p = new Employee();
                p.setDepartment(department);
                p.setName(name);
                p.setDesignation(designation);
                p.setJoiningYear(joiningYear);
                p.setSalary(salary);
                  em.persist(p);
                  em.getTransaction().commit();
                                  
              break;
              
          	case 2 : 
          		List<Employee> p1 = em.createQuery("from Employee").getResultList();
          		if (p1 != null) {
          			for(Employee val:p1) {
          				System.out.println(val);
          			}
          		} else {
          			System.out.println("not found.");
          		}
          		break;

          	case 3 :
          		System.out.println("enter Employee id for fatch");
          		int pId1 = sc.nextInt();
          		sc.nextLine();
          		Employee p2 = em.createQuery("from Employee where id = :id",Employee.class).setParameter("id", pId1).getSingleResult();
          		if(p2 != null) {
          			System.out.println(p2);
          		} else {
          			System.out.println("not found.");
          		}
          		break;
          		
          	 case 4 :       		          		
          		System.out.println("search Employee by department name: ");
          		String pId2= sc.nextLine();
          		List<Employee> p3 = em.createQuery("from Employee where department = :department",Employee.class).setParameter("department", pId2).getResultList();
          		if(p3 != null) {
          			for(Employee val:p3) {
          				System.out.println(val);
          			}
          		} else {
          			System.out.println("not found.");
          		}
          		break;

          	 case 5 :   
          		 System.out.println("Update Employee salary by ID.: ");
          		 int pId3= sc.nextInt();
           		 sc.nextLine();
          		 Employee p4 = em.createQuery("from Employee where id = :id",Employee.class).setParameter("id", pId3).getSingleResult();
          		 if(p4 != null) {
              		 System.out.println("enter new salary: ");
              		 double newSalary= sc.nextDouble();
              		 sc.nextLine();
          			 p4.setSalary(newSalary);
          		     System.out.println("updated successfully");     			
          		 } else {
          			 System.out.println("not found.");
          		 }
           		break;
           		
          	 case 6 : 
            	 em.getTransaction().begin();
          		 System.out.println("delete Employee by ID.: ");
          		 int pId4= sc.nextInt();
          		 sc.nextLine();
          		 int p5 = em.createQuery("delete Employee where id = :id").setParameter("id", pId4).executeUpdate();
          	 	 em.getTransaction().commit();
          		 if(p5 > 0) {
          			 System.out.println("deleted successfully");     			
          		 } else {
          			 System.out.println("not found.");
          		 }
          		 break;
          	 case 7 :  
          		 System.out.println("Find all Employees with salary above a given amount. -- enter n : ");
          		 int pId5= sc.nextInt();
          		 sc.nextLine();
          		 List<Employee> p6 = em.createQuery("from Employee where salary > :salary").setParameter("salary", pId5).getResultList();
          		 if(p6 != null ) {  
          			 for(Employee val:p6) {
          				 System.out.println(val);
          			 }
          		 } else {
          			 System.out.println("not found.");
          		 }
          		 break;
          	 case 8 :  
          		 System.out.println("enter department for count Employee.");
          		 String fatchCourse= sc.nextLine();
          		 long p7 = (Long) em.createQuery("select count(s) from Employee s where s.department = :department").setParameter("department", fatchCourse).getSingleResult();
          		 if(p7 > 0 ) {  
          				 System.out.println(p7);       			
          		 } else {
          			 System.out.println("not found.");
          		 }
          		 break;
          		 
          	 case 9 :  
          		 System.out.println("find the Employee with highest salary");
          		 Employee p8 = em.createQuery("select s from Employee s where s.salary = (select max(st.salary) from Employee st)", Employee.class).getSingleResult();
          		 if(p8 != null ) {  
          				 System.out.println(p8);       			
          		 } else {
          			 System.out.println("not found.");
          		 }
          		 break;
          	 case 10 :  
          		 System.out.println("find the Employee with lowest salary");
          		 Employee p9 = em.createQuery("select s from Employee s where s.salary = (select min(st.salary) from Employee st)", Employee.class).getSingleResult();
          		 if(p9 != null ) {  
          			 System.out.println(p9);       			
          		 } else {
          			 System.out.println("not found.");
          		 }
          		 break;
          	 case 11 :  
      			 System.out.println("enter admission year after n year.");
          		 int pId6= sc.nextInt();
          		 sc.nextLine();          		 
          		 List<Employee> p10 = em.createQuery("from Employee where joiningYear > :joiningYear").setParameter("joiningYear", pId6).getResultList();
          		 if(p10 != null ) {  
          			 for(Employee val:p10) {
          			      System.out.println(val);
          			 }
          		 } else {
          			 System.out.println("not found.");
          		 }
          		 break;
          	 case 12 :  
          		 List<Employee> p11 = em.createQuery("select s from Employee s order by s.salary desc ").getResultList();
          		 if(p11 != null ) {  
          			 for(Employee val:p11) {
          				 System.out.println(val);
          			 }
          		 } else {
          			 System.out.println("not found.");
          		 }
          		 break;
          	 case 13 :  
          		 List<Object[]> p12 = em.createQuery("select e.department, avg(e.salary) from Employee e group by e.department ").getResultList();
          		 if(p12 != null ) {  
          			 for(Object[] val:p12) {
          				 String dept = (String) val[0];
          				 Double avgS = (Double) val[1];
          				 System.out.println("Department: " + dept + " | Average Salary: " + avgS);
          			 }
          		 } else {
          			 System.out.println("not found.");
          		 }
          		 break;
          		 
          	 case 14 :  
          		 double p13 = (double) em.createQuery("select sum(e.salary) from Employee e ").getSingleResult();
          		 if(p13 > 0 ) {  
          			 System.out.println("Sum Salary: " + p13);
          		 } else {
          			 System.out.println("not found.");
          		 }
          		 break;
          		 
          	 case 15 : 
          		 em.getTransaction().begin();
      			 System.out.println("enter department for increace salry by 10%.");
          		 String dept1 = sc.nextLine();
          		 int p14 = (int) em.createQuery("update Employee e set e.salary=e.salary+(e.salary * 0.10) where e.department = :department ").setParameter("department", dept1).executeUpdate();
          		 em.getTransaction().commit();
          		 if(p14 > 0 ) {  
          			 System.out.println("salary updated successfully.");
          		 } else {
          			 System.out.println("not found.");
          		 }
          		 break;
          	 case 16 : 
          		 em.getTransaction().begin();
          		 System.out.println("enter salary for delete");
          		 double dept2 = sc.nextDouble();
          		 int p15 = (int) em.createQuery("delete Employee e where e.salary < :salary ").setParameter("salary", dept2).executeUpdate();
          		 em.getTransaction().commit();
          		 if(p15 > 0 ) {  
          			 System.out.println("salary updated successfully.");
          		 } else {
          			 System.out.println("not found.");
          		 }
          		 break;
          	 case 17 : 
          		 em.getTransaction().begin();
          		 System.out.println("enter latter start with: ");
          		 String dept3 = sc.nextLine();
          		 List<Employee> p16 = em.createQuery("from Employee e where e.name like :name ", Employee.class).setParameter("name", (dept3 +"%")).getResultList();
          		 em.getTransaction().commit();
          		 if(p16 != null ) {  
          			 for(Employee val:p16) {
          				 System.out.println(val);
          			 }
          		 } else {
          			 System.out.println("not found.");
          		 }
          		 break;
          		 
          	 case 18 : 
          		 em.getTransaction().begin();

          		 List<String> p17 = em.createQuery("select distinct e.department from Employee e").getResultList();
          		 em.getTransaction().commit();
          		 if(p17 != null ) {  
          			 for(String val:p17) {
          				 System.out.println(val);
          			 }
          		 } else {
          			 System.out.println("not found.");
          		 }
          		 break;
          	 case 19 : 
          		 em.getTransaction().begin();
          		 
          		 List<Object[]> p18 = em.createQuery("select e.department, count(e) from Employee e group by e.department").getResultList();
          		 em.getTransaction().commit();
          		 if(p18 != null ) {  
          			 for(Object[] val:p18) {
          				 System.out.println("department " +val[0] + " count "+ val[1]);
          			 }
          		 } else {
          			 System.out.println("not found.");
          		 }
          		 break;
          	 case 20 : 
          		 em.getTransaction().begin();
          		 
          		 List<Employee> p19 = em.createQuery("from Employee e where e.joiningYear = (select min(em.joiningYear) from Employee em )").getResultList();
          		 em.getTransaction().commit();
          		 if(p19 != null ) {  
          			 for(Employee val:p19) {
          				 System.out.println(val);
          			 }
          		 } else {
          			 System.out.println("not found.");
          		 }
          		 break;
          		 
          	case 21 : 
          		em.close();
          		factory.close();
          		System.out.println("exit Successfully");
          		return ;
          		
          	default : System.out.println("you enter roungh case number");	


          	}           
          }        
      }
  }

