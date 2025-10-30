package com.inforbeans.association;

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
        System.out.println("now you enter java world smile!!!");       
        Scanner sc = new Scanner(System.in);
        
        StandardServiceRegistry registry = new StandardServiceRegistryBuilder().configure("hibernate.cfg.xml").build();
        SessionFactory sessionFactory = new MetadataSources(registry).buildMetadata().buildSessionFactory();
        Session session = sessionFactory.openSession();
        
        Transaction tx1 = session.beginTransaction();
        Leptop laptop = new Leptop(101, "Asus");
        tx1.commit();
        Transaction tx2 = session.beginTransaction();

        // create student
        Student s1 = new Student();
        s1.setRollNo(1);
        s1.setName("kk");
        s1.setMarks(99);
        s1.setLeptop(laptop);
        session.persist(s1);
        tx2.commit();
        System.out.println("data set succefully");    
        
        // get Student
        Student stu = session.get(Student.class, 1);
        if(stu != null) {
        	System.out.println("data get successfully");
        	System.out.println(stu);      	
        }  else System.out.println("data not found");
        
        // update
        Student findStu = session.get(Student.class, 1);
        findStu.getLeptop().setName("dell");
        tx2.commit();

        
    	
        session.close();
        sessionFactory.close();
        
     }
}
